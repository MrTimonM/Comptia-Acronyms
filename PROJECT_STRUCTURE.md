# Project Structure 📁

This document provides a detailed overview of the CyberSec Acronyms app project structure.

## 🏗️ Root Directory

```
CyberSecAcronyms/
├── README.md                    # Main project documentation
├── LICENSE                      # MIT License
├── PROJECT_STRUCTURE.md         # This file - detailed structure
├── icon.png                     # Custom app icon (1MB)
├── build.gradle.kts            # Root project Gradle configuration
├── settings.gradle.kts         # Gradle settings
├── gradle.properties           # Gradle properties
├── gradlew                     # Gradle wrapper script (Unix)
├── gradlew.bat                 # Gradle wrapper script (Windows)
├── .gitignore                  # Git ignore rules
└── app/                        # Main application module
```

## 📱 App Module Structure

```
app/
├── build.gradle.kts            # App-level Gradle configuration
├── proguard-rules.pro         # ProGuard rules for release builds
├── .gitignore                  # App-specific git ignore
└── src/
    ├── main/                   # Main source set
    │   ├── assets/             # Static assets
    │   │   └── acronyms.json   # 320+ cybersecurity acronyms
    │   ├── java/               # Kotlin/Java source code
    │   │   └── com/acronyms/cybersecacronyms/
    │   │       ├── data/       # Data layer
    │   │       ├── ui/         # User interface layer
    │   │       └── theme/      # Custom themes
    │   ├── res/                # Android resources
    │   │   ├── drawable/       # Drawable resources
    │   │   ├── mipmap-*/      # App icons (multiple densities)
    │   │   ├── values/         # Colors, strings, themes
    │   │   └── mipmap-anydpi-v26/ # Adaptive icons
    │   └── AndroidManifest.xml # App manifest
    ├── androidTest/            # Android instrumentation tests
    └── test/                   # Unit tests
```

## 🔧 Source Code Structure

### Data Layer (`data/`)
```
data/
├── Acronym.kt                  # Data class for acronym information
├── AcronymRepository.kt        # Repository for loading acronyms from JSON
└── UserPreferences.kt          # DataStore preferences management
```

### UI Layer (`ui/`)
```
ui/
├── MainActivity.kt             # Main activity entry point
├── MainNavigation.kt           # Navigation configuration
├── MainViewModel.kt            # Main view model with business logic
├── MainViewModelFactory.kt     # Factory for creating view models
├── MainScreen.kt               # Main acronym display screen
├── QuizScreen.kt               # Quiz mode screen
├── SearchScreen.kt             # Search functionality screen
├── SettingsScreen.kt           # App settings screen
├── FavoritesScreen.kt          # Favorites management screen
├── SplashScreen.kt             # Animated splash screen
└── theme/                      # Custom theme definitions
    ├── Color.kt                # Custom color palettes
    ├── Theme.kt                # Theme application logic
    └── Type.kt                 # Typography definitions
```

### Resources (`res/`)
```
res/
├── drawable/                   # Vector drawables and images
├── mipmap-hdpi/               # High-density app icons
├── mipmap-mdpi/               # Medium-density app icons
├── mipmap-xhdpi/              # Extra high-density app icons
├── mipmap-xxhdpi/             # Extra extra high-density app icons
├── mipmap-xxxhdpi/            # Extra extra extra high-density app icons
├── mipmap-anydpi-v26/         # Adaptive icons for Android 8.0+
├── values/                     # Resource values
│   ├── colors.xml             # Color definitions
│   ├── strings.xml            # String resources
│   ├── themes.xml             # Theme definitions
│   └── ic_launcher_background.xml # Icon background color
└── values-night/               # Night mode resources
```

## 📊 Data Structure

### Acronym JSON Format
```json
{
  "ACRONYM": {
    "full_form": "Full Form of Acronym",
    "definition": "Detailed definition and explanation",
    "scenario": "Real-world usage example or scenario"
  }
}
```

### Example Entry
```json
{
  "3DES": {
    "full_form": "Triple Digital Encryption Standard",
    "definition": "A symmetric encryption algorithm that applies the DES cipher three times to each data block for enhanced security.",
    "scenario": "Used in secure communication protocols to encrypt sensitive data like financial transactions over the internet."
  }
}
```

## 🎨 Theme System

### Available Themes
1. **Dracula** - Dark theme with purple accents
2. **Palanight** - Dark theme with blue accents
3. **Tokyo Night** - Dark theme with blue-purple accents

### Theme Implementation
- Custom color palettes defined in `Color.kt`
- Theme switching logic in `Theme.kt`
- Material Design 3 integration
- Dynamic theme application

## 🚀 Build Configuration

### Gradle Files
- **Root `build.gradle.kts`** - Project-level configuration
- **App `build.gradle.kts`** - App-specific dependencies and settings
- **`settings.gradle.kts`** - Project modules configuration

### Dependencies
- **Jetpack Compose** - Modern UI framework
- **Navigation Compose** - Navigation between screens
- **DataStore** - Preferences storage
- **Gson** - JSON parsing
- **Lifecycle ViewModel** - MVVM architecture support

## 📱 Platform Requirements

- **Minimum SDK**: API 24 (Android 7.0 Nougat)
- **Target SDK**: API 36 (Android 14)
- **Compile SDK**: API 36
- **Kotlin Version**: 1.9.0+
- **Gradle Version**: 8.0+

## 🔍 Key Features Implementation

### Swipe Navigation
- Implemented in `MainScreen.kt`
- Uses `detectDragGestures` for touch detection
- Smooth animations with `graphicsLayer`
- Configurable sensitivity (currently 200px threshold)

### Quiz Mode
- Implemented in `QuizScreen.kt`
- Timer-based question revelation
- Configurable timer (5-30 seconds)
- Progressive learning approach

### Search Functionality
- Implemented in `SearchScreen.kt`
- Real-time filtering
- Search across acronym, full form, and definition
- Instant results display

### Favorites System
- Implemented in `FavoritesScreen.kt`
- Persistent storage using DataStore
- Toggle functionality
- Dedicated favorites view

## 🛠️ Development Workflow

1. **Clone Repository**
   ```bash
   git clone https://github.com/MrTimonM/Comptia-Acronyms.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Open project folder
   - Wait for Gradle sync

3. **Make Changes**
   - Edit source files
   - Modify resources
   - Update JSON data

4. **Build and Test**
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

5. **Commit and Push**
   ```bash
   git add .
   git commit -m "Description of changes"
   git push origin main
   ```

## 📚 Documentation Files

- **README.md** - Main project overview and getting started guide
- **PROJECT_STRUCTURE.md** - This detailed structure document
- **LICENSE** - MIT License terms
- **Code Comments** - Inline documentation throughout the codebase

## 🔗 External Dependencies

- **GitHub Repository**: [https://github.com/MrTimonM/Comptia-Acronyms](https://github.com/MrTimonM/Comptia-Acronyms)
- **CompTIA Resources**: Industry-standard cybersecurity terminology
- **Material Design 3**: Google's design system
- **Jetpack Compose**: Android's modern UI toolkit

---

*This structure document is part of the CyberSec Acronyms app project.*
*For more information, see the main [README.md](README.md) file.*
