# Sign Language Translation App - Complete Guide

## 🎯 Overview

This Android application demonstrates the power of on-device AI for real-time sign language
translation. Built with the RunAnywhere SDK, it offers two-way translation between sign language and
text, all running locally on your device for maximum privacy.

## 🌟 Key Features

### 1. Sign to Text Translation (Sign → Text)

Translate sign language gestures into written text in real-time.

**How it works:**

- Open the app and tap "Start" to begin recognition
- The camera monitors for sign language gestures
- Detected gestures appear with confidence scores
- Tap "Confirm" to save to history
- Tap "Interpret" for AI-powered context analysis

**Best Practices:**

- Ensure good lighting (natural light works best)
- Use a plain, contrasting background
- Hold gestures steady for 2-3 seconds
- Position yourself 2-3 feet from the camera
- Keep hands fully visible in frame

### 2. Text to Sign Translation (Text → Sign)

Convert written text into detailed sign language instructions.

**How it works:**

- Switch to "Text → Sign" mode in Settings
- Type your message in the text field
- Tap "Translate to Sign Language"
- Receive step-by-step ASL gesture instructions
- View detailed descriptions of each gesture

**Use Cases:**

- Learn new sign language phrases
- Prepare for sign language conversations
- Educational purposes
- Communication assistance

### 3. AI-Powered Interpretation

Get contextual understanding of gesture sequences.

**Features:**

- Analyzes multiple gestures in sequence
- Provides contextual interpretation
- Considers gesture flow and timing
- Offers natural language translations

### 4. Translation History

Keep track of all your translations with timestamps and confidence scores.

**Features:**

- Chronological list of all translations
- Timestamp for each translation
- Confidence percentage
- Original gesture and translation
- Scrollable history view

## 📱 User Interface Guide

### Main Screen Components

#### Top Bar

- **Title**: Shows current mode (Sign → Text or Text → Sign)
- **Settings Icon**: Access mode switching and history clearing
- **Models Icon**: Download and manage AI models

#### Status Bar

- **Status Message**: Current app state and instructions
- **Download Progress**: Shows when downloading models
- **Confidence Meter**: Real-time accuracy indicator (Sign → Text mode only)

#### Camera Preview (Sign → Text Mode)

- **Live Feed**: Shows camera view (currently simulated)
- **Detection Overlay**: Displays detected gestures
- **Recognition Indicator**: Animated when actively detecting

#### Control Buttons

- **Start/Stop**: Toggle gesture recognition
- **Confirm**: Save current detection to history
- **Interpret**: Get AI interpretation of gesture sequence

#### Input Area (Text → Sign Mode)

- **Text Field**: Multi-line input for messages
- **Translate Button**: Initiates AI translation

#### Translation History

- **History Card**: Expandable list of past translations
- **Item Count**: Shows total translations
- **Individual Results**: Timestamp, confidence, original, and translation

## 🔧 Settings & Configuration

### Translation Modes

#### Sign to Text Mode

Best for:

- Real-time communication
- Learning to understand sign language
- Capturing conversations
- Quick translations

#### Text to Sign Mode

Best for:

- Learning to perform signs
- Preparing conversations
- Educational purposes
- Reference material

### Model Management

#### Available Models

- **Qwen 2.5 0.5B Instruct Q6_K** (374 MB)
    - High-quality language understanding
    - Good balance of speed and accuracy
    - Recommended for general use

#### Model Operations

1. **Download**: Fetch model from cloud (one-time, requires internet)
2. **Load**: Load model into memory (required before use)
3. **Status**: Check if model is downloaded and loaded

#### Model Indicators

- ✅ **Green checkmark**: Model is loaded and ready
- 📥 **Download button**: Model available but not downloaded
- ▶️ **Load button**: Model downloaded but not loaded

## 🎓 How to Use

### First Time Setup

1. **Install the App**
   ```bash
   ./gradlew assembleDebug
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

2. **Grant Permissions**
    - Camera permission (for sign language recognition)
    - Storage permission (for model downloads)

3. **Download AI Model**
    - Tap "Models" icon
    - Select "Qwen 2.5 0.5B Instruct Q6_K"
    - Tap "Download" (requires ~400MB free space)
    - Wait for download to complete

4. **Load Model**
    - Tap "Load" on the downloaded model
    - Wait for "Model loaded! Ready to translate."

### Sign to Text Translation Workflow

1. **Start Recognition**
    - Ensure model is loaded
    - Tap "Start" button
    - Camera preview becomes active

2. **Perform Gestures**
    - Make sign language gestures
    - App detects and displays gestures
    - Confidence score shows in real-time

3. **Review Detection**
    - Check detected gesture overlay
    - Verify confidence percentage
    - Repeat gesture if confidence is low

4. **Save or Interpret**
    - **Confirm**: Save to history as-is
    - **Interpret**: Get AI analysis before saving

5. **View History**
    - Scroll through Translation History section
    - Review past translations
    - Check timestamps and confidence scores

### Text to Sign Translation Workflow

1. **Switch Modes**
    - Tap Settings icon
    - Select "Text → Sign" mode chip
    - Input area appears

2. **Enter Text**
    - Type your message
    - Can be multiple lines
    - Any length supported

3. **Translate**
    - Tap "Translate to Sign Language"
    - Wait for AI processing (5-30 seconds)
    - View detailed gesture instructions

4. **Learn Gestures**
    - Read step-by-step instructions
    - Practice each gesture
    - Refer back as needed

## 🔬 Technical Implementation

### Architecture Overview

```
┌─────────────────────────────────────┐
│         MainActivity.kt             │
│  (UI Layer - Jetpack Compose)       │
└─────────┬───────────────────────────┘
          │
          ↓
┌─────────────────────────────────────┐
│    SignLanguageViewModel.kt         │
│  (Business Logic & State)           │
└─────────┬───────────────────────────┘
          │
          ├──→ RunAnywhere SDK (AI Inference)
          ├──→ GestureSimulator (Demo Detection)
          └──→ Coroutines (Async Operations)
```

### Key Components

#### SignLanguageViewModel

- **State Management**: Manages all app state
- **AI Integration**: Interfaces with RunAnywhere SDK
- **Gesture Processing**: Buffers and analyzes gestures
- **Translation Logic**: Orchestrates sign-text conversion

#### GestureSimulator

- **Demo Purpose**: Simulates gesture detection
- **Production Note**: Replace with ML Kit or MediaPipe
- **Gesture Library**: 24 common ASL gestures
- **Detection Simulation**: Random gesture generation

#### RunAnywhere SDK Integration

- **Model Management**: Download and load AI models
- **Inference Engine**: On-device text generation
- **Streaming Support**: Real-time token generation
- **Privacy-First**: All processing on-device

### Data Flow

#### Sign to Text Flow

```
Camera Frame → Gesture Detection → Buffer → 
Confidence Check → Interpretation → Translation → History
```

#### Text to Sign Flow

```
User Input → AI Prompt → LLM Processing → 
Gesture Instructions → Translation Result → History
```

## 🎨 Customization Guide

### Adding New Gestures

Edit `GestureSimulator.kt`:

```kotlin
private val aslGestures = listOf(
    "Hello",
    "Goodbye",
    "Your New Gesture",  // Add here
    // ... more gestures
)
```

Add descriptions:

```kotlin
fun getGestureDescription(gesture: String): String {
    return when (gesture.lowercase()) {
        "your new gesture" -> "Description of how to perform it"
        // ... more descriptions
    }
}
```

### Customizing UI Colors

Edit theme files in `app/src/main/java/com/runanywhere/startup_hackathon20/ui/theme/`:

- `Color.kt` - Define color palette
- `Theme.kt` - Apply colors to components

### Adding More Models

Edit `MyApplication.kt`:

```kotlin
private suspend fun registerModels() {
    addModelFromURL(
        url = "your-model-url.gguf",
        name = "Your Model Name",
        type = "LLM"
    )
}
```

### Adjusting Gesture Buffer

Edit `SignLanguageViewModel.kt`:

```kotlin
private val maxBufferSize = 10  // Change this value
```

- **Lower values** (5-7): Faster response, less stable
- **Higher values** (15-20): More stable, slower response

### Modifying AI Prompts

Edit translation prompts in `SignLanguageViewModel.kt`:

For Text → Sign:

```kotlin
val prompt = """Your custom prompt here
Text: "$text"
Instructions:"""
```

For Interpretation:

```kotlin
val prompt = """Your custom interpretation prompt
Gestures: $gestures
Translation:"""
```

## 🚀 Advanced Features

### Future Enhancements

#### Real Hand Tracking

Integrate ML Kit Hand Detection:

```kotlin
implementation "com.google.mlkit:hand-detection:18.0.0"
```

Replace `GestureSimulator` with actual hand landmark detection.

#### Multi-Language Support

- Add support for BSL (British Sign Language)
- Add support for ISL (International Sign Language)
- Implement language selection in settings

#### Gesture Recording

- Record video of gestures
- Playback for learning
- Share translations with video

#### Learning Mode

- Tutorial for common gestures
- Practice mode with feedback
- Progress tracking

#### Offline Dictionary

- Pre-loaded gesture database
- Instant lookup without AI
- Faster common translations

## 📊 Performance Optimization

### Tips for Better Performance

1. **Model Selection**
    - Start with Qwen 2.5 0.5B (good balance)
    - Larger models = better quality, slower speed

2. **Memory Management**
    - Close other apps before translation
    - Clear history periodically
    - Unload model when not in use

3. **Detection Optimization**
    - Reduce buffer size for faster response
    - Increase buffer size for accuracy

4. **UI Smoothness**
    - Minimize recompositions
    - Use LazyColumn for long lists
    - Optimize state updates

## 🐛 Troubleshooting

### Common Issues and Solutions

#### "Please load a model first"

- **Problem**: No model loaded
- **Solution**: Download and load a model from Models section

#### Camera preview not showing

- **Problem**: Permission denied
- **Solution**: Grant camera permission in settings

#### Slow translations

- **Problem**: Device CPU limitations
- **Solution**: First translation is slower (warmup), subsequent ones faster

#### Low confidence scores

- **Problem**: Inconsistent gesture detection
- **Solution**: Improve lighting, hold gestures longer, use plain background

#### App crashes on translation

- **Problem**: Out of memory
- **Solution**: Close other apps, ensure largeHeap=true in manifest

## 📝 Development Notes

### Current Limitations

1. **Gesture Detection**: Currently simulated
    - Replace with real ML model for production
    - Consider MediaPipe or TensorFlow Lite

2. **Sign Language Support**: ASL only
    - Expand to other sign languages
    - Add language selection

3. **Offline Dictionary**: Not implemented
    - Would improve speed for common phrases
    - Reduce AI dependency

### Code Quality

- **Kotlin**: Modern Kotlin with coroutines
- **Compose**: Jetpack Compose UI
- **MVVM**: Clean architecture pattern
- **State Management**: StateFlow for reactive UI

### Testing Recommendations

1. **Unit Tests**: Test ViewModel logic
2. **UI Tests**: Test Compose components
3. **Integration Tests**: Test SDK integration
4. **Performance Tests**: Measure inference speed

## 🤝 Contributing

Want to improve the app? Here's how:

1. **Fork the repository**
2. **Create a feature branch**
3. **Make your changes**
4. **Test thoroughly**
5. **Submit a pull request**

### Areas for Contribution

- Real gesture detection implementation
- Additional sign languages
- UI/UX improvements
- Performance optimizations
- Documentation improvements
- Bug fixes

## 📚 Resources

### Sign Language Resources

- [ASL Dictionary](https://www.handspeak.com/)
- [Sign Language 101](https://www.signlanguage101.com/)
- [Deaf Culture](https://www.nad.org/)

### Technical Resources

- [RunAnywhere SDK Docs](https://github.com/RunanywhereAI/runanywhere-sdks)
- [CameraX Documentation](https://developer.android.com/training/camerax)
- [ML Kit Hand Detection](https://developers.google.com/ml-kit/vision/pose-detection)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)

### AI/ML Resources

- [GGUF Model Format](https://github.com/ggerganov/llama.cpp)
- [On-Device ML](https://www.tensorflow.org/lite)
- [MediaPipe](https://google.github.io/mediapipe/)

## 📄 License

This project follows the RunAnywhere SDK license.

## 🙏 Acknowledgments

- RunAnywhere SDK team for the AI inference engine
- Sign language community for inspiration
- Open source contributors

---

**Built with ❤️ for accessibility and inclusion**
