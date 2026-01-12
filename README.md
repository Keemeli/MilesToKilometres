# Miles to Kilometers Converter

Android app built with Kotlin and Jetpack Compose that converts miles to kilometers.

## Features
- Real-time conversion as you type
- Clean, simple UI matching the design specification
- Conversion rate: 1 mile = 1.609 kilometers

## How to Run

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK installed
- JDK 8 or higher

### Steps
1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to the `MilesToKilometers` folder
4. Click "OK" to open the project
5. Update `local.properties` with your Android SDK path
6. Wait for Gradle to sync
7. Click the "Run" button or press Shift+F10
8. Select an emulator or connected device

## Project Structure
```
MilesToKilometers/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/milestokilometers/
│           │   └── MainActivity.kt
│           └── res/
│               └── values/
│                   └── strings.xml
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Technology Stack
- Kotlin
- Jetpack Compose (Material3)
- Android SDK 24+ (Android 7.0+)
