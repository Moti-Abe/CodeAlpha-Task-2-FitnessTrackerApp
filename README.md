# Fitness Tracker App (DigitalTrainer)

DigitalTrainer is a Kotlin + Jetpack Compose Android app focused on workouts, nutrition, and reminders, with multi-language support and a demo map screen, submitted as a task for the CodeAlpha Internship.

## Screenshots

| Onboarding - Language | Onboarding - Focus Area | Onboarding - Loader |
|:---:|:---:|:---:|
| <img src="docs/screenshots/onboarding_language.png" width="220"> | <img src="docs/screenshots/onboarding_focus.png" width="220"> | <img src="docs/screenshots/onboarding_loading.png" width="220"> |
| **Workout Categories** | **Workout Details** | **Exercise Details** |
| <img src="docs/screenshots/workout_categories.png" width="220"> | <img width="420" height="888" alt="Screenshot 2026-07-19 112012" src="https://github.com/user-attachments/assets/23c91fbf-ae1a-4e47-848d-613452d5a70f" />
 | <img src="docs/screenshots/exercise_details.png" width="220"> |
| **Nutrition Info** | **Meal Reminders** | **Profile Settings** |
| <img src="docs/screenshots/nutrition.png" width="220"> | <img src="docs/screenshots/meal_reminders.png" width="220"> | <img src="docs/screenshots/profile.png" width="220"> |

## Features
- Onboarding flow: language, gender, goal, focus area, and user info
- Workout categories and exercise detail pages
- Nutrition page with meal reminders
- Demo map screen (static image)
- Per-app language switching (English, Amharic, Oromo)

## Architecture
- MVVM with Hilt for dependency injection
- Room for local database storage (workouts, exercises, nutrition data)
- DataStore for preferences (theme and language)

## CodeAlpha Internship Submission
- **Task**: Task 2 - Fitness Tracker App
- **Purpose**: Developed and submitted as part of the Mobile App Development Internship at CodeAlpha.
- **Scope**: Features include workout categories, detailed exercise instructions, localized nutrition guidelines, and persistent meal reminder notifications using Room and AlarmManager.

## Tech stack
- Kotlin, Jetpack Compose, Material 3
- MVVM, Hilt
- Room, DataStore

## Getting started
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run the `app` configuration on an emulator or device.

## Notes
- Meal reminders use alarms and notifications. On Android 13+, allow notification permission when prompted.
- The map screen is a static placeholder image for demo purposes.
- If you plan to add a real Google Map, set a valid API key in `app/src/main/AndroidManifest.xml`.

## Android components overview
- Notifications: Meal reminder notifications scheduled from the Nutrition page.
- Menus: App navigation is handled with Compose Navigation and top-bar icon actions.
- Dialogs: Time picker dialog is used for setting meal reminder times.
- Location (GPS): Not implemented yet; planned for a future live map feature.
- Google Map: Demo-only static map image (no live GPS or maps SDK).
- Shared preferences: Theme preference stored using SharedPreferences.
- Files: Not used directly; assets are bundled in `res/`.
- SQLite: Accessed via Room (local database for workouts, exercises, nutrition data).
- Content provider: Not implemented yet.
- Web service (network communication): Not implemented yet (offline-first data).
- Background and foreground services: Not used; reminders are scheduled with alarms/receivers.
