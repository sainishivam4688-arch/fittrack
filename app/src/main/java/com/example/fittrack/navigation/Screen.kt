package com.example.fittrack.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {

    @Serializable
    data object Home : Screen

    @Serializable
    data object Bmi : Screen

    @Serializable
    data object Diet : Screen

    @Serializable
    data object MuscleTraining : Screen

    @Serializable
    data object Steps : Screen

    @Serializable
    data object WorkoutRoutine : Screen

    @Serializable
    data object AddExercise : Screen
}

@Serializable
data class Exercises(
    val muscleName: String
)