package com.example.fittrack.model

import kotlinx.serialization.Serializable

@Serializable
data class RoutineSet(
    val id: Int,
    val weight: String = "",
    val reps: String = ""
)

@Serializable
data class RoutineExercise(
    val id: Int,
    val name: String,
    val sets: List<RoutineSet> = listOf(RoutineSet(id = 1))
)