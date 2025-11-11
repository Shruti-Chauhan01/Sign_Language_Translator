package com.runanywhere.startup_hackathon20

import android.content.Context
import android.graphics.Bitmap
import androidx.camera.core.ImageProxy
import kotlinx.coroutines.runBlocking

/**
 * Helper class for gesture detection from camera frames.
 * Implements throttling to avoid processing every single frame.
 * Uses SignLanguageModel for actual gesture recognition.
 */
class GestureDetectionHelper(private val context: Context) {

    private var lastProcessedTime = 0L
    private val processingIntervalMs = 500L // Process every 500ms
    private val signLanguageModel = SignLanguageModel(context)

    init {
        // Initialize the model asynchronously
        runBlocking {
            signLanguageModel.initialize()
        }
    }

    /**
     * Check if enough time has passed since last processing
     */
    fun shouldProcessFrame(): Boolean {
        val currentTime = System.currentTimeMillis()
        return if (currentTime - lastProcessedTime >= processingIntervalMs) {
            lastProcessedTime = currentTime
            true
        } else {
            false
        }
    }

    /**
     * Convert ImageProxy to Bitmap for ML processing
     * (Placeholder for production implementation)
     */
    fun convertImageProxyToBitmap(imageProxy: ImageProxy): Bitmap? {
        // In production, this would:
        // 1. Convert YUV image to RGB
        // 2. Rotate based on device orientation
        // 3. Scale to appropriate size for ML model
        // 4. Return bitmap for processing

        // For now, create a placeholder bitmap for the model
        return try {
            Bitmap.createBitmap(640, 480, Bitmap.Config.ARGB_8888)
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Detect gestures from bitmap using the SignLanguageModel
     */
    fun detectGesturesFromBitmap(bitmap: Bitmap): List<String> {
        return try {
            val result = signLanguageModel.processFrame(bitmap)
            if (result != null && result.confidence > 0.6f) {
                listOf(result.gesture)
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Get detailed gesture information
     */
    fun detectGestureWithDetails(bitmap: Bitmap): GestureRecognitionResult? {
        return try {
            signLanguageModel.processFrame(bitmap)
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Reset the detection timing and gesture buffer
     */
    fun reset() {
        lastProcessedTime = 0L
        signLanguageModel.reset()
    }

    /**
     * Release resources
     */
    fun release() {
        signLanguageModel.release()
    }
}
