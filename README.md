# Kaamatan Card

## Project Overview

Kaamatan Card is an Android application developed to display and navigate through digital greeting cards inspired by the Kaamatan Harvest Festival in Sabah, Malaysia.

The application provides users with four greeting cards, each containing an image and a corresponding festive greeting message.

## Features

- Displays four Kaamatan greeting cards.
- Provides Next and Previous navigation buttons.
- Supports continuous navigation between greeting cards.
- Displays festive images and greeting messages.

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Gradle

## Project Structure

- `MainActivity.kt` – Main application entry point and greeting card interface.
- `ui/theme/` – Application theme, colours and typography.
- `res/` – Application resources, including images and other Android resources.
- `app/build.gradle.kts` – Application build configuration and dependencies.

## Requirements

- Android Studio
- Android SDK compatible with the project configuration
- A compatible JDK for the Gradle version

## Running the Application

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle Sync to complete.
4. Connect an Android device or start an emulator.
5. Run the application using Android Studio.

Alternatively, build the application using the Gradle wrapper:

```bash
./gradlew :app:assembleDebug
```

On Windows:

```bash
gradlew.bat :app:assembleDebug
```

## Project Status

This repository contains the original version of Kaamatan Card, preserved as the initial software baseline for the Software Evolution Management assignment.