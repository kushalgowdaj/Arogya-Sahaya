# Arogya-Sahaya Local

A complete offline healthcare companion Android application designed for elderly rural patients in India.

## Features
- **Offline First**: Entirely relies on Room Database for data storage. No internet connection is required.
- **Elderly Friendly UI**: Designed with high contrast, large typography, and simple navigation elements using Material Design.
- **MVVM Architecture**: Follows best practices with Room, Repository, and ViewModel architecture.
- **Medical Profile**: Offline profile creation for the patient (Age, Gender, Blood Group, Conditions).
- **Pill Reminder**: Reminders using WorkManager/AlarmManager with fallback notifications.
- **Vital Log**: Daily logging of Blood Pressure, Heart Rate, and Blood Glucose.
- **Health Graphing**: Beautiful 7-day vitals trends using MPAndroidChart.
- **ASHA Calendar**: Calendar UI to track health camp dates and visits.
- **Emergency SOS**: Large red button to trigger an emergency intent call to a saved emergency contact.

## Project Structure
- `com.kushal.arogyasahaya.activities`: Contains UI entry points (`SplashActivity`, `MainActivity`).
- `com.kushal.arogyasahaya.fragments`: Contains modular UI screens (Home, Profile, Vitals, Medicines, Calendar).
- `com.kushal.arogyasahaya.database`: Room database definition.
- `com.kushal.arogyasahaya.dao`: Data Access Objects for database querying.
- `com.kushal.arogyasahaya.entities`: Room tables for Profile, Medicines, Vitals, and Visits.
- `com.kushal.arogyasahaya.repository`: Repository layer bridging DB and ViewModels.
- `com.kushal.arogyasahaya.viewmodel`: SharedViewModel storing UI state.
- `com.kushal.arogyasahaya.workers`: Background workers for reminders.
- `com.kushal.arogyasahaya.notifications`: Alarm and Notification receivers.
- `com.kushal.arogyasahaya.adapters`: RecyclerView adapters.

## Setup Instructions

### Prerequisites
- **Android Studio Giraffe/Hedgehog/Iguana** (or newer)
- **Java 17**
- **Android SDK** API level 34 (Target SDK)
- Minimum SDK API level 24

### How to Run
1. Open **Android Studio**.
2. Click **Open** and select the root directory `Arogya-Sahaya`.
3. Wait for the Gradle sync to finish downloading dependencies (`Room`, `WorkManager`, `MPAndroidChart`, etc.).
4. Connect an Android device or start an Emulator.
5. Click the green **Run** button (Shift + F10) to deploy.

### Build APK
1. In Android Studio, go to **Build** > **Build Bundle(s) / APK(s)** > **Build APK(s)**.
2. For a release build, go to **Build** > **Generate Signed Bundle / APK**.
3. Create or provide a keystore and configure the release signature.
4. The generated APK will be located in `app/build/outputs/apk/release/`.

## Common Fixes
- **Gradle Sync Fails**: Ensure you are using a Gradle JDK that supports Java 17. Go to `Settings > Build, Execution, Deployment > Build Tools > Gradle` and set the Gradle JDK to 17.
- **Notification Permission**: On Android 13+ (API 33+), the app will request the `POST_NOTIFICATIONS` permission automatically based on the `targetSdk`.
- **Chart Missing**: Ensure you have a valid connection to `jitpack.io` during gradle sync, as `MPAndroidChart` requires it.

## Author
Kushal S J
