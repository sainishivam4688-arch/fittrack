package com.example.fittrack.model

import kotlinx.serialization.Serializable

@Serializable
data class SavedRoutine(
    val id: Int,
    val title: String,
    val exercises: List<RoutineExercise>
)