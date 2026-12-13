package com.example.fittrack.utils

object BmiCalculator {

    fun calculate(
        heightCm: Double,
        weightKg: Double
    ): Double {

        require(heightCm > 0) {
            "Height must be greater than zero."
        }

        require(weightKg > 0) {
            "Weight must be greater than zero."
        }

        val heightMeters = heightCm / 100.0

        return weightKg / (heightMeters * heightMeters)
    }

    fun getCategory(bmi: Double): String {

        return when {
            bmi < 18.5 -> "Underweight"
            bmi < 25.0 -> "Normal weight"
            bmi < 30.0 -> "Overweight"
            else -> "Obesity"
        }
    }
}

