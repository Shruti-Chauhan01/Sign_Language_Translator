package com.runanywhere.startup_hackathon20

import android.content.Context
import android.util.Log
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * CameraX-based camera preview composable.
 * Displays live camera feed and uses SignLanguageModel for gesture recognition.
 */
@Composable
fun CameraPreview(
    modifier: Modifier = Modifier,
    onGesturesDetected: (List<String>) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    val gestureDetectionHelper = remember { GestureDetectionHelper(context) }

    val previewView = remember {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
        }
    }

    DisposableEffect(Unit) {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

        cameraProviderFuture.addListener({
            try {
                val cameraProvider = cameraProviderFuture.get()
                bindCameraPreview(
                    context = context,
                    lifecycleOwner = lifecycleOwner,
                    cameraProvider = cameraProvider,
                    previewView = previewView,
                    cameraExecutor = cameraExecutor,
                    gestureDetectionHelper = gestureDetectionHelper,
                    onGesturesDetected = onGesturesDetected
                )
            } catch (e: Exception) {
                Log.e("CameraPreview", "Failed to bind camera: ${e.message}")
            }
        }, ContextCompat.getMainExecutor(context))

        onDispose {
            gestureDetectionHelper.release()
            cameraExecutor.shutdown()
        }
    }

    AndroidView(
        factory = { previewView },
        modifier = modifier.fillMaxSize()
    )
}

/**
 * Binds camera use cases (preview and analysis) to the lifecycle.
 */
private fun bindCameraPreview(
    context: Context,
    lifecycleOwner: LifecycleOwner,
    cameraProvider: ProcessCameraProvider,
    previewView: PreviewView,
    cameraExecutor: ExecutorService,
    gestureDetectionHelper: GestureDetectionHelper,
    onGesturesDetected: (List<String>) -> Unit
) {
    // Unbind all use cases before rebinding
    cameraProvider.unbindAll()

    // Preview use case
    val preview = Preview.Builder()
        .build()
        .also {
            it.setSurfaceProvider(previewView.surfaceProvider)
        }

    // Image analysis use case for gesture detection
    val imageAnalysis = ImageAnalysis.Builder()
        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
        .build()
        .also { analysis ->
            analysis.setAnalyzer(cameraExecutor) { imageProxy ->
                // Process frame for gesture detection
                processFrameForGestures(imageProxy, gestureDetectionHelper, onGesturesDetected)
                imageProxy.close()
            }
        }

    // Select front camera for sign language
    val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

    try {
        // Bind use cases to camera lifecycle
        cameraProvider.bindToLifecycle(
            lifecycleOwner,
            cameraSelector,
            preview,
            imageAnalysis
        )
        Log.d("CameraPreview", "Camera bound successfully")
    } catch (e: Exception) {
        Log.e("CameraPreview", "Failed to bind use cases: ${e.message}")
    }
}

/**
 * Process camera frame for gesture detection.
 * Uses throttling to avoid processing every frame.
 */
private fun processFrameForGestures(
    imageProxy: androidx.camera.core.ImageProxy,
    gestureDetectionHelper: GestureDetectionHelper,
    onGesturesDetected: (List<String>) -> Unit
) {
    // Only process frames at intervals to avoid overwhelming the system
    if (!gestureDetectionHelper.shouldProcessFrame()) {
        return
    }

    // Convert imageProxy to Bitmap and process
    val bitmap = gestureDetectionHelper.convertImageProxyToBitmap(imageProxy) ?: return
    val detectedGestures = gestureDetectionHelper.detectGesturesFromBitmap(bitmap)

    if (detectedGestures.isNotEmpty()) {
        onGesturesDetected(detectedGestures)
    }
}
