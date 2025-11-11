# 🤖 Sign Language Translator App

**Bridging the gap between gestures and words through AI-powered on-device translation.**

---

## 👥 Team: BitRebels

**Project Title**: Sign Language Translator

**Developed by**:

- 👩‍💻 **Ananya Kirar**
- 👨‍💻 **Ayush Shrivastav**
- 👩‍💻 **Shruti Chauhan**
- 🧑‍💻 **Tiya Mehta**

---

## 🧠 Overview

The **Sign Language Translator App** is an Android application that translates sign language
gestures into text and speech in real time.

Built using **RunAnywhere SDK**, it performs **on-device AI inference** — meaning all processing
happens locally on your phone, keeping it fast, private, and offline-capable.

### 🎯 What Makes This Special

- ✅ **Proper Sign Language Model** - 11 supported ASL gestures with rule-based classification
- ✅ **Temporal Smoothing** - 15-frame buffer for stable, noise-free recognition
- ✅ **LLM-Powered Interpretation** - Context-aware translation using on-device AI
- ✅ **Real-time Camera Processing** - Live gesture detection with CameraX
- ✅ **Extensible Architecture** - Ready for MediaPipe/TensorFlow Lite integration

---

## 🌟 Features

### Core Features

- ✅ **On-Device AI Translation** – Gesture detection runs entirely offline
- ✅ **Real-Time Recognition** – Instant gesture-to-text translation using your camera
- ✅ **11 ASL Gestures Supported** – A, B, D, V, W, Y, 5, OK, Good, Hello, I Love You
- ✅ **Confidence Scoring** – Real-time confidence metrics (0.5-0.9)
- ✅ **LLM Interpretation** – Contextual understanding of gesture sequences
- ✅ **Privacy Friendly** – No cloud processing, all data stays on your device

### User Experience

- 📖 **Interactive Onboarding** – Beautiful 4-page instruction guide
- 🔐 **User Authentication** – Secure sign-up and login system
- 👤 **User Profiles** – Personalized experience with name and email
- ⚙️ **Comprehensive Settings** – Model management, themes, notifications
- 🎨 **Theme Support** – Light, dark, and system themes
- 📜 **Translation History** – Timestamped records with confidence scores

### Technical Features

- 🎥 **Live Camera Preview** – Real-time front camera feed
- 📊 **Temporal Smoothing** – 15-frame buffer for stable recognition
- 🤖 **Dual Translation Modes** – Sign-to-Text and Text-to-Sign
- 💾 **Model Management** – Download and manage AI models in-app
- 🔒 **Privacy-First** – All processing happens on-device

---

## 🎓 Supported ASL Gestures

The app recognizes **11 ASL gestures** with high accuracy:

| Gesture        | Description                         | Confidence | Use Case               |
|----------------|-------------------------------------|------------|------------------------|
| **A**          | Closed fist, thumb to side          | 80%        | ASL alphabet           |
| **B**          | Four fingers extended, thumb tucked | 85%        | ASL alphabet           |
| **D**          | Index finger pointing up            | 85%        | ASL alphabet           |
| **V**          | Peace sign (index + middle)         | 85%        | ASL alphabet / Victory |
| **W**          | Three middle fingers extended       | 80%        | ASL alphabet           |
| **Y**          | Shaka sign (thumb + pinky)          | 85%        | ASL alphabet           |
| **5**          | All five fingers extended           | 90%        | Numbers / Open hand    |
| **OK**         | Thumb + index touching              | 85%        | Common word            |
| **Good**       | Thumbs up                           | 85%        | Common word            |
| **Hello**      | Open hand, palm forward             | 85%        | Greeting               |
| **I Love You** | Thumb + index + pinky               | 90%        | Common phrase          |

---

## 🚀 Quick Start

### 1. Build and Run

```bash
./gradlew assembleDebug
# Or open in Android Studio and click Run
```

### 2. Complete Onboarding

When you first launch the app:

1. **View Instructions** – Navigate through 4 informative pages
2. **Learn Features** – Understand Sign-to-Text and Text-to-Sign modes
3. **Setup Checklist** – See what you need to get started

### 3. Sign Up or Login

After onboarding:

1. **Create Account** – Enter your name, email, and password (stored locally)
2. **Or Login** – If you already have an account
3. **Skip Option** – Available if you want to try the app first

### 4. Grant Camera Permission

When you first launch the app, **grant camera permission** to enable live gesture recognition.

### 5. Download a Model

1. Launch the app
2. Tap the **Models** icon in the top bar
3. Select a model (recommended: **"Qwen 2.5 0.5B Instruct Q6_K"** - 374 MB)
4. Tap **Download** and wait for it to complete

### 6. Load the Model

1. After download, tap **Load**
2. Wait for the message: **"Model loaded! Ready to translate."**

### 7. Start Translating!

#### Sign-to-Text Mode:

1. Tap **Start** to begin camera recognition
2. **Your camera will activate** showing a live preview
3. Make ASL gestures in front of the camera
4. Watch detected gestures appear with confidence scores
5. Tap **Confirm** to save to history
6. Or tap **Interpret** for AI-powered interpretation

#### Text-to-Sign Mode:

1. Tap Settings and switch to **"Text → Sign"** mode
2. Type any message in the text field
3. Tap **"Translate to Sign Language"**
4. Receive detailed step-by-step ASL instructions

---

## 🧩 Available Models

| Model                           | Size   | Speed | Best For                          |
|---------------------------------|--------|-------|-----------------------------------|
| **SmolLM2 360M Q8_0**           | 119 MB | ⚡⚡⚡   | Quick demos, testing              |
| **Qwen 2.5 0.5B Instruct Q6_K** | 374 MB | ⚡⚡    | General translation (Recommended) |
| **Llama 3.2 1B Instruct Q6_K**  | 815 MB | ⚡     | Detailed interpretation           |

---

## ⚙️ Technical Details

### 🏗️ Architecture

```
Camera Feed (CameraX)
    ↓
GestureDetectionHelper (Frame throttling - 500ms)
    ↓
SignLanguageModel
    ├── Hand Feature Extraction
    │   ├── Finger states (extended/closed)
    │   ├── Palm orientation (up/down/left/right/forward)
    │   ├── Hand position (x, y, z coordinates)
    │   ├── Finger angles (thumb-index, etc.)
    │   └── Palm size (normalization)
    │
    ├── ASL Gesture Classifier
    │   ├── Rule-based classification (11 gestures)
    │   ├── Confidence scoring (0.5-0.9)
    │   └── Gesture descriptions
    │
    └── Gesture Buffer (15 frames)
        ├── Temporal smoothing
        ├── Stability detection
        └── Noise filtering
            ↓
SignLanguageViewModel
    ├── Gesture sequence tracking
    ├── Translation history
    └── LLM interpretation (RunAnywhere SDK)
            ↓
User Interface
    ├── Real-time gesture display
    ├── Confidence indicators
    └── Translation history
```

### 🧱 SDK Components Used

- 🧠 **RunAnywhere Core SDK** – Model management & component architecture
- ⚡ **LlamaCpp Module** – On-device LLM inference (7 ARM64 variants)
- 📸 **CameraX** – Modern camera API with live preview
- 🎯 **Custom SignLanguageModel** – Hand feature extraction & classification
- 🔄 **Kotlin Coroutines** – Async operations and streaming responses

### 🗂️ Key Files

**Model Components**:

- `SignLanguageModel.kt` - Core gesture recognition model
- `ASLGestureClassifier` - Rule-based gesture classification
- `GestureBuffer` - Temporal smoothing and stability detection

**Infrastructure**:

- `MyApplication.kt` - SDK initialization and model registration
- `SignLanguageViewModel.kt` - Business logic, state management, AI translation
- `CameraPreviewScreen.kt` - CameraX live preview implementation
- `GestureDetectionHelper.kt` - Frame throttling and processing

**UI**:

- `MainActivity.kt` - Main UI with camera integration
- `SettingsScreen.kt` - Settings, profile, model management
- `OnboardingScreen.kt` - First-run experience
- `AuthScreen.kt` - Authentication flow

### 🎮 How Gesture Recognition Works

#### 1. Hand Feature Extraction
```kotlin
data class HandFeatures(
    val fingerStates: FingerStates,      // Which fingers are extended
    val palmOrientation: PalmOrientation, // Palm facing direction
    val handPosition: HandPosition,       // Position in frame
    val handedness: String,               // Left or Right hand
    val fingerAngles: FingerAngles,       // Angles between fingers
    val palmSize: Float                   // Size for normalization
)
```

### 2. Gesture Classification

Rule-based classification examines finger configurations:

```kotlin
// Example: V gesture (peace sign)
extendedCount == 2 && 
fingerStates.index && 
fingerStates.middle 
    → Classification("V", 0.85f, "Peace sign - letter V in ASL")
```

### 3. Temporal Smoothing

15-frame buffer provides stable recognition:

```
final_confidence = (avg_confidence × 0.7) + (stability × 0.3)
```

#### 3. LLM Interpretation
```kotlin
// Text-to-Sign
Input: "Hello, how are you?"
Output: "1. HELLO: Wave your open hand with palm facing forward
         2. HOW: Form fists, knuckles touching, rotate upward..."

// Sign-to-Text
Input: "V → 5 → D → Good"
Output: "Victory to everyone, pointing out that things are good!"
```

---

## 📱 Requirements

- Android 7.0 (API 24) or higher
- **Camera permission** (required for live preview)
- ~400 MB free storage (for AI model)
- Internet connection (for downloading models only)
- **Device with front camera**
- 2GB+ RAM recommended (4GB+ for larger models)

---

## 🧰 Troubleshooting

### ❌ Camera not working

- **Grant camera permission** in Settings
- Restart app after granting access
- Ensure camera isn't used by another app

### ⚠️ Model not showing or loading

- Wait a few seconds after app startup
- Tap **Refresh** in Models section
- Check Logcat for SDK initialization errors

### 🐢 Slow or delayed translation

- Use a smaller model (SmolLM2 360M)
- Ensure good lighting and plain background
- Hold gestures steady for 2-3 seconds

### 💥 App crashes

- Ensure `largeHeap="true"` is set in AndroidManifest.xml
- Close other apps to free memory
- Use smaller model for your device

### 📉 Low gesture recognition confidence
- **Ensure good lighting** - Bright, even lighting works best
- **Plain background** - Reduces visual noise
- **Hold gestures steady** - 2-3 seconds for stability
- **Center your hand** - Keep hand visible in frame
- **Use supported gestures** - See list of 11 supported ASL signs

---

## 💡 Usage Tips

### For Best Recognition Results:
1. **Lighting**: Use well-lit environment with even lighting
2. **Background**: Plain, contrasting background
3. **Distance**: Stay 2-3 feet from camera
4. **Steadiness**: Hold gestures for 2-3 seconds (buffer needs stability)
5. **Framing**: Keep hands within camera frame and visible
6. **Supported Gestures**: Use the 11 recognized ASL gestures

### For Better AI Translations:
1. **Load the model first**: Ensure model is loaded before attempting translation
2. **Be patient**: First generation may take longer (model warmup)
3. **Clear gestures**: Perform distinct, well-formed signs
4. **Use confirmation**: Confirm gestures before interpreting for better accuracy
5. **Gesture sequences**: Multiple gestures provide more context for LLM

---

## 🔮 Future Enhancements

### Completed ✅

- [x] **Proper sign language model** - Rule-based classification
- [x] **11 ASL gestures supported** - A, B, D, V, W, Y, 5, OK, Good, Hello, I Love You
- [x] **Temporal smoothing buffer** - 15-frame stability detection
- [x] **LLM interpretation** - Context-aware translation
- [x] **Live camera preview** - CameraX integration

### Planned 🚧

- [ ] ✨ **Bidirectional Translation** – Convert text or speech into sign animations
- [ ] ✨ **Multi-Language Support** – Translate recognized text into multiple languages
- [ ] ✨ **MediaPipe Integration** – Real hand landmark detection
- [ ] ✨ **Custom TensorFlow Lite Models** – Production-grade gesture recognition
- [ ] ✨ **Sign Dataset Expansion** – Train models with more regional signs
- [ ] ✨ **Accessibility Features** – Add haptic feedback and dark mode
- [ ] ✨ **Chat Mode** – Enable two-way sign-text conversation
- [ ] ✨ **Dynamic Gestures** – Motion-based sign recognition
- [ ] ✨ **Two-Hand Gestures** – Support for complex ASL signs
- [ ] ✨ **Custom Gesture Training** – Let users add their own gestures

---

## 📚 Resources

### Documentation

- **[Sign Language Model Guide](SIGN_LANGUAGE_MODEL_GUIDE.md)** - Complete technical documentation (
  700+ lines)
- **[Implementation Summary](SIGN_LANGUAGE_MODEL_SUMMARY.md)** - What was implemented and how it
  works
- *
  *[Quick Start Guide](app/src/main/java/com/runanywhere/startup_hackathon20/QUICK_START_ANDROID.md)
  ** - Detailed getting started guide
- **[RunAnywhere SDK Documentation](RUNANYWHERE_SDK_COMPLETE_GUIDE.md)** - Full SDK guide

### External Resources
- [RunAnywhere SDK Repository](https://github.com/RunanywhereAI/runanywhere-sdks)
- [ASL Learning Resources](https://www.start-american-sign-language.com/)
- [MediaPipe Hand Landmarker](https://developers.google.com/mediapipe/solutions/vision/hand_landmarker)
- [Gesture Recognition Dataset (Example)](https://www.kaggle.com/datasets/grassknoted/asl-alphabet)

---

## 🪪 License

This project follows the **RunAnywhere SDK License** and is intended for educational and research
purposes only.

---

## ❤️ Made With

Built using:

- 💻 **Kotlin + Jetpack Compose**
- 🧠 **RunAnywhere SDK**
- 📸 **CameraX**
- 🎯 **Custom Sign Language Model**
- 🤖 **LLM-powered interpretation**

---

## 🎉 Accessibility

This app aims to bridge communication gaps for the deaf and hard-of-hearing community. The current
version features a **comprehensive sign language model** with:

- ✅ 11 supported ASL gestures
- ✅ Rule-based classification with temporal smoothing
- ✅ LLM-powered contextual interpretation
- ✅ Real-time camera processing
- ✅ Extensible architecture for ML model integration

---

## 🤝 Contributing

Contributions are welcome! Whether it's:
- Adding more ASL gestures to the classifier
- Improving recognition accuracy
- Integrating MediaPipe or custom ML models
- Adding support for more sign languages
- Enhancing the UI/UX
- Fixing bugs

Feel free to open issues or submit pull requests.

---

## 🙏 Acknowledgments

Special thanks to:

- **RunAnywhere Team** for the amazing on-device AI SDK
- **ASL Community** for gesture resources and datasets
- **Our Team (BitRebels)** for bringing this vision to life

---

**Made with ❤️ by Team BitRebels for accessibility and inclusive communication**

*Empowering everyone to communicate through the universal language of gestures.*

