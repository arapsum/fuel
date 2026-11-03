# Fuel

A separate native Jetpack Compose nutrition app matching the supplied dark UI reference. All food, nutrition, health, and history data is illustrative.

## Run

Open this folder in Android Studio and run `app` on Android 8.0 or newer. Requires JDK 17+ and Android SDK 36. Configure `ANDROID_HOME` or the untracked `local.properties` with your SDK location.

```bash
./gradlew assembleDebug
```

Installable APK: `app/build/outputs/apk/debug/app-debug.apk`. Application ID: `com.fuel.app`; Fuel installs alongside Verdant.

## Explore

- **Home:** calorie ring, nutrient goals, quick actions, macro distribution, and water logging.
- **Meals:** Today / Yesterday / Tomorrow, grouped entries, serving controls, and empty meals.
- **Food details:** large food photo, favorites, servings, macros, additional nutrition, vitamins, and meal logging.
- **Progress and Profile:** sample weekly activity, editable calorie target, reminders, and favorite foods.
- **Search, scan, and voice:** interactive demo flows using bundled sample foods. No camera, microphone, network service, or account is required.

Meal quantities, favorites, goals, and water intake survive activity recreation with Compose saved state. A new app session starts with sample data. Screens scroll on compact devices; wide windows use a navigation rail.

The three reference screens have Android Studio `@Preview` functions.

## Checks

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug assembleDebugAndroidTest
./gradlew connectedDebugAndroidTest
```

Unit tests cover nutrition totals, day isolation, removal, water limits, and favorites. The instrumented flow exercises the three reference screens, logging, and favorites, and saves real-device screenshots to the app's external `files/screenshots` directory.

Verified on the connected Samsung SM_G990E: both instrumented tests pass at font scales 0.9 and 1.3. The six screen captures passed visual review. The original font setting was restored, and Fuel was left open. See [phone test results](docs/testing.md).

## Assets

Manrope is bundled under the [SIL Open Font License](docs/Manrope-OFL.txt). Food images were generated for this project using the built-in image generation tool; their [provenance and generation prompts](docs/assets.md) are included. All graphs are Compose Canvas / Material components, and icons are Material Icons.
