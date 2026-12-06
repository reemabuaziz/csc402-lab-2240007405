# Study Planner — Lecture 12 (lab12)

This project is the supplied Lecture 11 Study Planner updated to match the
CSC 402 Lecture 12 Build Guide.

## Lecture 12 changes
- Added WorkManager dependency (`androidx.work:work-runtime-ktx:2.12.0`).
- Added `POST_NOTIFICATIONS` permission to the manifest.
- Added `res/drawable/ic_notification.xml`.
- Added `AirplaneMode.kt` for the airplane-mode BroadcastReceiver and
  Compose `rememberAirplaneModeOn()` registration lifecycle.
- Added `NotificationHelper.kt` for the notification channel and notification.
- Added `NotificationPermission.kt` for the Android 13+ permission prompt.
- Added `ReminderWorker.kt` for the daily periodic reminder and unfinished-task
  count.
- Added `countUnfinished()` to `StudyTaskDao.kt`.
- Added `onRemindMe()` to `TodayViewModel.kt` (one-time work after 10 seconds).
- Updated `TodayScreen.kt` with the focus banner, permission request, and
  Remind me action.
- Updated `MainActivity.kt` to create the channel and enqueue daily work.

The existing Room database, task model, repository, theme, and task UI were
retained.

## Run
1. Open this folder in Android Studio.
2. Allow Gradle sync to finish.
3. Use an Android 13+ (API 33+) emulator/device to test notification permission.
4. Run the app and allow notifications.
5. Toggle Airplane mode to test the focus banner.
6. Add at least one unfinished task, tap **Remind me**, swipe the app away
   from Recent apps (do not Force Stop), and wait about 10 seconds.
7. In Android Studio, open View > Tool Windows > App Inspection >
   Background Task Inspector to inspect `daily_reminder`.

## Build verification note
The source and XML were checked in this environment, but a Gradle build could
not be completed because the Gradle 9.6.0 distribution was not cached and this
environment could not resolve `services.gradle.org`. Android Studio should
download the wrapper/dependencies during sync when network access is available.
