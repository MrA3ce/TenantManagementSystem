# Tenant Management System – Group A

## Project Overview
The Tenant Management System is an Android application developed using Kotlin
to help manage tenant-related activities, including rent and bill management,
tenant records, and other property management functions.

## Technologies Used
- Kotlin
- Android Studio
- Android SDK
- XML Layouts
- SharedPreferences
- GitHub

## Member 6 Contributions

### Settings Module
- Developed the Settings screen.
- Implemented bill reminder day selection.
- Added customizable bill categories.
- Implemented saving of settings locally using SharedPreferences.

### Category Validation
- Prevents users from entering blank categories.
- Prevents duplicate categories.
- Duplicate checking is case-insensitive.
- Displays feedback messages using Toast notifications.

### Unit Testing
Implemented unit tests for CategoryValidator, including:
- Valid category acceptance.
- Blank category rejection.
- Duplicate category rejection.
- Case-insensitive duplicate detection.
- Whitespace-only category rejection.

### Testing
Manual testing was conducted to confirm:
- Categories can be added successfully.
- Categories remain saved after restarting the application.
- Reminder settings remain saved after reopening Settings.
- Duplicate categories are rejected.
- Blank categories are rejected.

Automated unit tests were executed successfully using Gradle.

## Running Unit Tests

In Android Studio:

1. Open the project.
2. Open the Gradle terminal.
3. Run:

```bash
gradlew.bat testDebugUnitTest