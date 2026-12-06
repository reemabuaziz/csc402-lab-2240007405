# StudyPlanner — CSC 402 Lecture 8

This is an Android Studio project implementing the Today screen described in `CSC 402 – Lecture 8 Build Guide`.

## Open and run
1. Extract the ZIP file.
2. Open Android Studio → **Open** → select the `StudyPlanner` folder (the folder containing `settings.gradle.kts`).
3. Wait for Gradle sync to finish. If Android Studio asks to install Android SDK Platform 36 or Build Tools, accept.
4. Create/select an Android emulator (or connect an Android phone with USB debugging enabled).
5. Press the green **Run ▶** button.

## Expected app behavior
- A loading spinner appears for about 1.5 seconds.
- Three tasks appear: Read Chapter 11, Lab 8 report, and Revise SQL joins.
- Checking a task shows **Marked as done** at the bottom.
- Tapping **Help** shows **Tick a task when you finish it** at the bottom.

## Project files
The six application files are in `app/src/main/java/com/example/studyplanner/`:
`StudyTask.kt`, `TodayUiState.kt`, `FakeTaskRepository.kt`, `TodayViewModel.kt`, `TodayScreen.kt`, and `MainActivity.kt`.
