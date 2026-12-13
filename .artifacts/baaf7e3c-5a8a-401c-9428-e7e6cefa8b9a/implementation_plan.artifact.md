# Implementation Plan - Add Previews to Screens

Add Jetpack Compose Previews to all screen Composable functions in the project to facilitate UI development and testing within Android Studio.

## Proposed Changes

### Screens Component

Add `@Preview` functions to the following screen files. Each preview will wrap the screen in the `FitTrackTheme` to ensure correct styling.

#### [MODIFY] [BmiScreen.kt](file:///C:/Users/Asus/Desktop/andriod app development/fittrack/app/src/main/java/com/example/fittrack/screens/BmiScreen.kt)
- Add `@Preview` function `BmiScreenPreview`.
- Add necessary imports for `@Preview` and `FitTrackTheme`.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/Asus/Desktop/andriod app development/fittrack/app/src/main/java/com/example/fittrack/screens/HomeScreen.kt)
- Add `@Preview` function `HomeScreenPreview`.
- Provide dummy lambdas for `onBmiClick` and `onWorkoutClick`.
- Add necessary imports for `@Preview` and `FitTrackTheme`.

#### [MODIFY] [ExerciseListScreen.kt](file:///C:/Users/Asus/Desktop/andriod app development/fittrack/app/src/main/java/com/example/fittrack/screens/ExerciseListScreen.kt)
- Add `@Preview` function `ExerciseListScreenPreview`.
- Provide a sample muscle name (e.g., "Chest").
- Add necessary imports for `@Preview` and `FitTrackTheme`.

#### [MODIFY] [MuscleTrainingScreen.kt](file:///C:/Users/Asus/Desktop/andriod app development/fittrack/app/src/main/java/com/example/fittrack/screens/MuscleTrainingScreen.kt)
- Move `@Preview` from `MuscleTrainingScreen` to a new `MuscleTrainingScreenPreview` function.
- Provide a dummy lambda for `onMuscleClick`.
- Ensure `FitTrackTheme` is used in the preview.

## Verification Plan

### Automated Tests
- Run `gradlew assembleDebug` to ensure the project still builds correctly.

### Manual Verification
- The user can open each file in Android Studio and check the "Design" or "Split" view to verify that the Previews render correctly.
