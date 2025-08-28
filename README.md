# CyberSec Acronyms App 🛡️

A professional, distraction-free Android application for learning cybersecurity acronyms with beautiful themes and interactive features.

## ✨ Features

- **📚 320+ Cybersecurity Acronyms** - Comprehensive collection from CompTIA and industry standards
- **🎨 Beautiful Themes** - Dracula, Palanight, and Tokyo Night themes optimized for eye comfort
- **🔄 Smooth Swipe Navigation** - Intuitive up/down swiping between acronyms with smooth animations
- **🔍 Smart Search** - Find acronyms by short form, full form, or definition
- **⭐ Favorites System** - Mark and track your memorized acronyms
- **🧠 Quiz Mode** - Test your knowledge with configurable timers
- **⚙️ Customizable Settings** - Control what information to display
- **🚀 Animated Splash Screen** - Engaging cybersecurity-themed loading experience

## 🎯 Perfect For

- **CompTIA Security+** candidates
- **Cybersecurity students** and professionals
- **IT professionals** learning security concepts
- **Anyone** interested in cybersecurity terminology

## 🛠️ Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **State Management**: Kotlin Coroutines + StateFlow
- **Data Storage**: Jetpack DataStore Preferences
- **Navigation**: Jetpack Navigation Compose
- **JSON Parsing**: Gson
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36 (Android 14)

## 📱 Screenshots

### Main Screen
- Swipe up/down to navigate between acronyms
- Beautiful card-based design with smooth animations
- Quick access to favorites, quiz, and settings

### Quiz Mode
- Test your knowledge with configurable timers
- Progressive difficulty with answer revelation
- Track your learning progress

### Search & Favorites
- Powerful search across all acronym data
- Organize your memorized acronyms
- Easy access to frequently used terms

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK API 24+
- Kotlin 1.9.0+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/MrTimonM/Comptia-Acronyms.git
   cd Comptia-Acronyms
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Open the project folder
   - Wait for Gradle sync to complete

3. **Build and Run**
   - Connect an Android device or start an emulator
   - Click "Run" or press Shift+F10
   - The app will install and launch automatically

### Building from Command Line

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug
```

## 📁 Project Structure

```
app/
├── src/main/
│   ├── assets/
│   │   └── acronyms.json          # 320+ cybersecurity acronyms
│   ├── java/com/acronyms/cybersecacronyms/
│   │   ├── data/                  # Data layer
│   │   │   ├── Acronym.kt        # Data model
│   │   │   ├── AcronymRepository.kt # Data loading
│   │   │   └── UserPreferences.kt # User settings
│   │   ├── ui/                    # UI layer
│   │   │   ├── MainScreen.kt     # Main acronym display
│   │   │   ├── QuizScreen.kt     # Quiz mode
│   │   │   ├── SearchScreen.kt   # Search functionality
│   │   │   ├── SettingsScreen.kt # App settings
│   │   │   ├── FavoritesScreen.kt # Favorites management
│   │   │   ├── SplashScreen.kt   # Animated splash
│   │   │   ├── MainNavigation.kt # Navigation logic
│   │   │   ├── MainViewModel.kt  # Business logic
│   │   │   └── theme/            # Custom themes
│   │   └── MainActivity.kt       # App entry point
│   └── res/                       # Resources
│       ├── mipmap-*/             # App icons
│       └── values/               # Colors, strings, themes
```

## 🎨 Customization

### Adding New Acronyms
Edit `app/src/main/assets/acronyms.json`:
```json
{
  "NEW": {
    "full_form": "New Example Acronym",
    "definition": "Description of the acronym",
    "scenario": "Real-world usage example"
  }
}
```

### Custom Themes
Modify `app/src/main/java/com/acronyms/cybersecacronyms/ui/theme/Color.kt` to add new color schemes.

### App Icon
Replace `icon.png` in the root directory and rebuild to update the app icon.

## 🔧 Configuration

### Quiz Timer
- Default: 10 seconds
- Range: 5-30 seconds
- Adjustable in Settings → Quiz Settings

### Display Options
- Show/Hide definitions
- Show/Hide scenarios
- Configurable in Settings → Display Settings

### Theme Selection
- Dracula (default)
- Palanight
- Tokyo Night
- Select in Settings → Theme Settings

## 📊 Data Source

The app includes 320+ cybersecurity acronyms covering:
- **Network Security**
- **Cryptography**
- **Access Control**
- **Risk Management**
- **Incident Response**
- **Compliance & Governance**
- **And much more...**

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **CompTIA** for cybersecurity standards and terminology
- **Jetpack Compose** team for the amazing UI framework
- **Material Design 3** for design principles
- **Open source community** for inspiration and tools

## 📞 Support

- **Issues**: [GitHub Issues](https://github.com/MrTimonM/Comptia-Acronyms/issues)
- **Discussions**: [GitHub Discussions](https://github.com/MrTimonM/Comptia-Acronyms/discussions)
- **Wiki**: [Project Wiki](https://github.com/MrTimonM/Comptia-Acronyms/wiki)

## 🚀 Roadmap

- [ ] **Offline Mode** - Download acronyms for offline use
- [ ] **Progress Tracking** - Track learning progress over time
- [ ] **Spaced Repetition** - AI-powered learning algorithm
- [ ] **Dark/Light Theme** - Automatic theme switching
- [ ] **Export/Import** - Backup and restore favorites
- [ ] **Statistics** - Learning analytics and insights
- [ ] **Multi-language** - Support for international users

---

**Made with ❤️ for the cybersecurity community**

*Version 1.0.1 | Developer: OlafRedSword*

