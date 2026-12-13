package com.example.fittrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign

@Composable
fun BmiScreen() {

    var height by remember {
        mutableStateOf("")
    }

    var weight by remember {
        mutableStateOf("")
    }

    var bmi by remember {
        mutableStateOf<Double?>(null)
    }

    var category by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Top
    ) {
        Spacer(
            modifier = Modifier.height(80.dp)
        )
        Spacer(
            modifier = Modifier.width(40.dp)
        )

        Text(
            text = "BMI CALCULATOR ",
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Enter your height and weight.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
                .copy(alpha = 0.65f)
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )



        OutlinedTextField(
            value = height,
            onValueChange = {
                height = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Height (cm)")
            },
            placeholder = {
                Text("Example: 175")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )


        OutlinedTextField(
            value = weight,
            onValueChange = {
                weight = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Weight (kg)")
            },
            placeholder = {
                Text("Example: 70")
            },
            singleLine = true,

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )



        Button(
            onClick = {

                val heightValue =
                    height.toDoubleOrNull()

                val weightValue =
                    weight.toDoubleOrNull()

                if (
                    heightValue != null &&
                    weightValue != null &&
                    heightValue > 0 &&
                    weightValue > 0
                ) {

                    val heightInMeters =
                        heightValue / 100.0

                    val calculatedBmi =
                        weightValue /
                                (
                                        heightInMeters *
                                                heightInMeters
                                        )

                    bmi = calculatedBmi

                    category =
                        when {

                            calculatedBmi < 18.5 ->
                                "Underweight"

                            calculatedBmi < 25.0 ->
                                "Normal weight"

                            calculatedBmi < 30.0 ->
                                "Overweight"

                            else ->
                                "Obesity"
                        }

                } else {

                    bmi = null

                    category =
                        "Please enter valid height and weight."
                }
            },

            modifier = Modifier.fillMaxWidth(),

            shape =
                RoundedCornerShape(16.dp)
        ) {

            Text(
                text = "Calculate BMI"
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )


        if (bmi != null) {

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape =
                    RoundedCornerShape(24.dp),

                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme
                                .surfaceVariant
                    )
            ) {

                Column(
                    modifier =
                        Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "Your BMI",
                        style =
                            MaterialTheme.typography
                                .titleMedium
                    )

                    Spacer(
                        modifier =
                            Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            String.format(
                                "%.1f",
                                bmi
                            ),

                        style =
                            MaterialTheme.typography
                                .displayMedium,

                        color =
                            MaterialTheme.colorScheme
                                .primary
                    )

                    Spacer(
                        modifier =
                            Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            "Status: $category",

                        style =
                            MaterialTheme.typography
                                .titleLarge
                    )
                }
            }
        }


        if (
            bmi == null &&
            category.isNotEmpty()
        ) {

            Text(
                text = category,

                color =
                    MaterialTheme.colorScheme
                        .error,

                modifier =
                    Modifier.padding(
                        top = 16.dp
                    )
            )
        }
    }
}

