package com.example.fittrack.utils

import android.content.Context
import com.example.fittrack.model.SavedRoutine
import com.example.fittrack.model.RoutineExercise
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

object RoutineStorage {

    private const val PREFS_NAME = "fittrack_routines"
    private const val ROUTINES_KEY = "saved_routines"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    fun getRoutines(context: Context): List<SavedRoutine> {

        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        val savedData = prefs.getString(ROUTINES_KEY, null)
            ?: return emptyList()

        return try {
            json.decodeFromString<List<SavedRoutine>>(savedData)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveRoutine(
        context: Context,
        title: String,
        exercises: List<RoutineExercise>
    ): List<SavedRoutine> {

        val routines = getRoutines(context)

        val nextId = (routines.maxOfOrNull { it.id } ?: 0) + 1

        val newRoutine = SavedRoutine(
            id = nextId,
            title = title,
            exercises = exercises
        )

        val updatedRoutines = routines + newRoutine

        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit()
            .putString(
                ROUTINES_KEY,
                json.encodeToString(updatedRoutines)
            )
            .apply()

        return updatedRoutines
    }

    fun deleteRoutine(
        context: Context,
        routineId: Int
    ): List<SavedRoutine> {

        val updatedRoutines = getRoutines(context)
            .filterNot { it.id == routineId }

        val prefs = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit()
            .putString(
                ROUTINES_KEY,
                json.encodeToString(updatedRoutines)
            )
            .apply()

        return updatedRoutines
    }
}