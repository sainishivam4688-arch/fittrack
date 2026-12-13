package com.example.fittrack.utils

import android.content.Context

data class DailyActivity(
    val date: String,
    val steps: Int,
    val calories: Int
)

class StepHistory(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "fittrack_history",
            Context.MODE_PRIVATE
        )

    fun saveDay(
        date: String,
        steps: Int,
        calories: Int
    ) {
        preferences.edit()
            .putInt("${date}_steps", steps)
            .putInt("${date}_calories", calories)
            .apply()
    }

    fun getHistory(): List<DailyActivity> {

        val dates = preferences.all.keys
            .filter { key ->
                key.endsWith("_steps")
            }
            .map { key ->
                key.removeSuffix("_steps")
            }
            .sorted()

        return dates.map { date ->
            DailyActivity(
                date = date,
                steps = preferences.getInt("${date}_steps", 0),
                calories = preferences.getInt("${date}_calories", 0)
            )
        }
    }
}