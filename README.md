# MyBrand Portfolio Android App

A professional 2-screen Android portfolio application showcasing personal branding and projects with modern Material Design 3.

## Student Information
- **Name**: Pusetso Borantisi
- **Student ID**: 2230282
- **Email**: pusetro142@gmail.com
- **GitHub**: [@pusetsoxvii](https://github.com/pusetsoxvii)
- **LinkedIn**: [Pusetso Borantisi](https://linkedin.com/in/pusetso-borantisi)

## Features

### Screen 1: Login Screen
- Clean modern UI with Material Design components
- Username field (Student ID)
- Password field with validation rules
- "Remember Me" checkbox
- Professional error handling
- Blue theme with Material Design 3

**Login Credentials**:
- Student ID: `2230282`
- Password: `Bor@0282` (First 3 letters of surname + @ + last 4 digits of Student ID)

### Screen 2: Profile Screen
- **Branding Header**: Profile photo, name, title, and professional slogan
- **About Me Section**: Professional bio (150-200 words)
- **Skills Section**: 8 skills with animated progress bars
  - TypeScript (85%)
  - JavaScript (85%)
  - Java (80%)
  - C++ (75%)
  - C# (75%)
  - MERN Stack (80%)
  - MySQL (80%)
  - GitHub (90%)
- **Portfolio Projects**: 4 project cards with details
  - Sammy - Social Media AI Agent
  - Tic Tac Toe Game
  - Movie Finder
  - GitHub Quiz App
- **Achievements**: 4 professional certifications and awards
- **Contact Section**: Email, phone, LinkedIn, and GitHub links
- **Functional Contact Button**: Opens email or phone dialer

## Tech Stack

- **Language**: Java
- **UI Framework**: Material Design 3
- **Min SDK**: 27 (Android 8.1)
- **Target SDK**: 36
- **Build System**: Gradle with Kotlin DSL
- **Architecture**: Activity-based with Intent navigation

## Material Design Components Used

- MaterialCardView
- MaterialButton
- MaterialCheckBox
- TextInputLayout & TextInputEditText
- ShapeableImageView
- MaterialToolbar
- CoordinatorLayout
- NestedScrollView
- ProgressBar (Material styled)

## Project Structure

```
app/src/main/
├── java/com/example/mybrand_portfolio_android_2230282/
│   ├── MainActivity.java          # Login screen logic
│   └── ProfileActivity.java       # Profile screen logic
├── res/
│   ├── layout/
│   │   ├── activity_main.xml      # Login UI
│   │   ├── activity_profile.xml   # Profile UI
│   │   ├── item_skill.xml         # Skill progress bar template
│   │   ├── item_project.xml       # Project card template
│   │   └── item_achievement.xml   # Achievement badge template
│   ├── values/
│   │   ├── colors.xml             # App color palette
│   │   ├── strings.xml            # All text resources
│   │   └── styles.xml             # Custom styles
│   └── drawable/
│       └── profile_picture.jpg    # Profile photo
└── AndroidManifest.xml
```

## Design Specifications

### Color Palette
- Primary Blue: `#2196F3`
- Primary Blue Dark: `#1976D2`
- Error Red: `#F44336`
- Success Green: `#4CAF50`
- Orange Accent: `#FF9800`
- Background Light: `#FAFAFA`
- Card Background: `#FFFFFF`

### Typography
- App Name: 32sp, Bold
- Section Titles: 20sp, Bold
- Full Name: 24sp, Bold
- Professional Title: 16sp
- Body Text: 14sp
- Helper Text: 12sp

## Installation

### Prerequisites
- Android Studio (latest version)
- JDK 11 or higher
- Android SDK 27 or higher

### Build Instructions

1. Clone the repository:
```bash
git clone https://github.com/pusetsoxvii/mybrand-portfolio-android-2230282.git
```

2. Open the project in Android Studio

3. Sync Gradle files

4. Build the APK:
```bash
./gradlew assembleDebug
```

5. APK will be generated at:
```
app/build/intermediates/apk/debug/app-debug.apk
```

### Running the App

1. Connect an Android device or start an emulator
2. Click "Run" in Android Studio
3. Login with credentials:
   - Student ID: `2230282`
   - Password: `Bor@0282`

## Features in Detail

### Authentication
- Custom validation logic
- Password follows specific pattern rule
- Error handling with user-friendly messages
- Secure navigation to profile screen

### Contact Functionality
The "Contact Me" button provides:
- Email option (opens email client)
- Call option (opens phone dialer)
- Pre-filled contact information

### Projects Showcase
1. **Sammy - Social Media AI Agent**
   - Deployed at sammy.africacodefoundry.com
   - Role: Project Manager
   - Tech: React, Node.js, AI/ML, ERP Integration

2. **Tic Tac Toe Game**
   - Live: [tic-tac-toe-lyart-gamma.vercel.app](https://tic-tac-toe-lyart-gamma.vercel.app/)
   - Tech: React, JavaScript, Vercel

3. **Movie Finder**
   - Live: [movie-finder-bice-theta.vercel.app](https://movie-finder-bice-theta.vercel.app/)
   - Tech: React, REST API, Vercel

4. **GitHub Quiz App**
   - Tech: React, JavaScript, GitHub API, Vercel

## Screenshots

(Add screenshots here)

## Download APK

Download the latest APK from the [Releases](https://github.com/pusetsoxvii/mybrand-portfolio-android-2230282/releases) section.

## License

This project is created for educational purposes as part of a portfolio assignment.

## Contact

**Pusetso Borantisi**
- Email: pusetro142@gmail.com
- Phone: +266 59036416
- GitHub: [@pusetsoxvii](https://github.com/pusetsoxvii)
- LinkedIn: [Pusetso Borantisi](https://linkedin.com/in/pusetso-borantisi)

---

**Professional Slogan**: "Code with purpose. Build with power. Ship with confidence."

Built with Material Design 3 | Android SDK 27+ | 2026
