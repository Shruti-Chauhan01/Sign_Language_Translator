package com.runanywhere.startup_hackathon20

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runanywhere.sdk.models.ModelInfo
import com.runanywhere.sdk.public.RunAnywhere
import com.runanywhere.sdk.public.extensions.listAvailableModels
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TranslationResult(
    val originalGesture: String,
    val translatedText: String,
    val confidence: Float,
    val timestamp: Long = System.currentTimeMillis()
)

data class SignLanguageState(
    val isRecognizing: Boolean = false,
    val translationHistory: List<TranslationResult> = emptyList(),
    val currentTranslation: String = "",
    val statusMessage: String = "Ready to translate",
    val confidence: Float = 0f,
    val availableModels: List<ModelInfo> = emptyList(),
    val currentModelId: String? = null,
    val downloadProgress: Float? = null,
    val mode: TranslationMode = TranslationMode.SIGN_TO_TEXT
)

enum class TranslationMode {
    SIGN_TO_TEXT,
    TEXT_TO_SIGN
}

class SignLanguageViewModel : ViewModel() {

    private val _state = MutableStateFlow(SignLanguageState())
    val state: StateFlow<SignLanguageState> = _state

    private val gestureBuffer = mutableListOf<String>()
    private val maxBufferSize = 10

    init {
        loadAvailableModels()
    }

    private fun loadAvailableModels() {
        viewModelScope.launch {
            try {
                val models = listAvailableModels()
                _state.value = _state.value.copy(
                    availableModels = models,
                    statusMessage = if (models.isEmpty()) "Initializing..." else "Ready - Please download and load a model"
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    statusMessage = "Error loading models: ${e.message}"
                )
            }
        }
    }

    fun downloadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(statusMessage = "Downloading model...")
                RunAnywhere.downloadModel(modelId).collect { progress ->
                    _state.value = _state.value.copy(
                        downloadProgress = progress,
                        statusMessage = "Downloading: ${(progress * 100).toInt()}%"
                    )
                }
                _state.value = _state.value.copy(
                    downloadProgress = null,
                    statusMessage = "Download complete! Please load the model."
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    statusMessage = "Download failed: ${e.message}",
                    downloadProgress = null
                )
            }
        }
    }

    fun loadModel(modelId: String) {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(statusMessage = "Loading model...")
                val success = RunAnywhere.loadModel(modelId)
                if (success) {
                    _state.value = _state.value.copy(
                        currentModelId = modelId,
                        statusMessage = "Model loaded! Ready to translate."
                    )
                } else {
                    _state.value = _state.value.copy(statusMessage = "Failed to load model")
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    statusMessage = "Error loading model: ${e.message}"
                )
            }
        }
    }

    fun processGestureFrame(gestures: List<String>) {
        if (!_state.value.isRecognizing || _state.value.currentModelId == null) return

        // Add gestures to buffer
        gestureBuffer.addAll(gestures)
        if (gestureBuffer.size > maxBufferSize) {
            gestureBuffer.removeAt(0)
        }

        // Update current translation with most common gesture
        if (gestureBuffer.isNotEmpty()) {
            val mostCommon =
                gestureBuffer.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key
            if (mostCommon != null && mostCommon != _state.value.currentTranslation) {
                _state.value = _state.value.copy(
                    currentTranslation = mostCommon,
                    confidence = gestureBuffer.count { it == mostCommon }
                        .toFloat() / gestureBuffer.size
                )
            }
        }
    }

    fun confirmTranslation() {
        val current = _state.value.currentTranslation
        if (current.isNotEmpty()) {
            val result = TranslationResult(
                originalGesture = current,
                translatedText = current,
                confidence = _state.value.confidence
            )
            _state.value = _state.value.copy(
                translationHistory = _state.value.translationHistory + result,
                currentTranslation = ""
            )
            gestureBuffer.clear()
        }
    }

    fun translateTextToSign(text: String) {
        if (_state.value.currentModelId == null) {
            _state.value = _state.value.copy(statusMessage = "Please load a model first")
            return
        }

        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(
                    statusMessage = "Generating sign language description..."
                )

                val prompt = """Convert the following text into sign language instructions. 
Describe the gestures needed in American Sign Language (ASL):

Text: "$text"

Provide clear, step-by-step sign language gestures:"""

                var response = ""
                RunAnywhere.generateStream(prompt).collect { token ->
                    response += token
                }

                val result = TranslationResult(
                    originalGesture = text,
                    translatedText = response.trim(),
                    confidence = 1.0f
                )

                _state.value = _state.value.copy(
                    translationHistory = _state.value.translationHistory + result,
                    statusMessage = "Translation complete"
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    statusMessage = "Translation failed: ${e.message}"
                )
            }
        }
    }

    fun interpretGestureSequence(gestures: String) {
        if (_state.value.currentModelId == null) {
            _state.value = _state.value.copy(statusMessage = "Please load a model first")
            return
        }

        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(
                    statusMessage = "Interpreting sign language..."
                )

                val prompt =
                    """You are a sign language interpreter. Analyze the following gesture sequence and provide the meaning:

Gestures detected: $gestures

What is the person trying to communicate? Provide a clear, concise translation:"""

                var response = ""
                RunAnywhere.generateStream(prompt).collect { token ->
                    response += token
                }

                val result = TranslationResult(
                    originalGesture = gestures,
                    translatedText = response.trim(),
                    confidence = _state.value.confidence
                )

                _state.value = _state.value.copy(
                    translationHistory = _state.value.translationHistory + result,
                    statusMessage = "Interpretation complete",
                    currentTranslation = ""
                )
                gestureBuffer.clear()
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    statusMessage = "Interpretation failed: ${e.message}"
                )
            }
        }
    }

    fun toggleRecognition() {
        val newState = !_state.value.isRecognizing
        _state.value = _state.value.copy(
            isRecognizing = newState,
            statusMessage = if (newState) "Recognition started - analyzing camera feed" else "Recognition paused"
        )

        // No need for gesture simulation - camera frames provide real gestures
        if (!newState) {
            // Clear buffer when stopping
            gestureBuffer.clear()
            _state.value = _state.value.copy(
                currentTranslation = "",
                confidence = 0f
            )
        }
    }

    fun switchMode(mode: TranslationMode) {
        _state.value = _state.value.copy(
            mode = mode,
            currentTranslation = "",
            statusMessage = when (mode) {
                TranslationMode.SIGN_TO_TEXT -> "Mode: Sign to Text"
                TranslationMode.TEXT_TO_SIGN -> "Mode: Text to Sign"
            }
        )
        gestureBuffer.clear()
    }

    fun clearHistory() {
        _state.value = _state.value.copy(
            translationHistory = emptyList(),
            currentTranslation = ""
        )
        gestureBuffer.clear()
    }

    fun refreshModels() {
        loadAvailableModels()
    }

    override fun onCleared() {
        super.onCleared()
    }
}
