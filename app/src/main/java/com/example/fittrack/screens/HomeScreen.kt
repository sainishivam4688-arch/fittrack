package com.example.fittrack.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.fittrack.utils.StepCounter

private val BackgroundColor = Color(0xFF0B0D12)
private val CardColor = Color(0xFF171A22)
private val BlueColor = Color(0xFF35B8C4)
private val PurpleColor = Color(0xFF8570E8)

@Composable
fun HomeScreen(
    onBmiClick: () -> Unit,
    onWorkoutClick: () -> Unit
) {

    val context = LocalContext.current



    val stepCounter = remember {
        StepCounter(context)
    }

    val sensorSteps by stepCounter.steps.collectAsState()
    val calories by stepCounter.calories.collectAsState()

    LaunchedEffect(Unit) {
        stepCounter.refresh()
    }



    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 24.dp
            ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {



        item {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            ) {

                Text(
                    text = "FitTrack",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Your health, your progress.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.65f)
                )
            }
        }



        item {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = CardColor,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "Today's Activity",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Steps and calories burned",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.60f)
                )

                Spacer(modifier = Modifier.height(20.dp))

                if (sensorSteps > 0 || calories > 0) {

                    ActivityPieChart(
                        steps = sensorSteps.toFloat(),
                        calories = calories.toFloat(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                    )

                } else {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp),
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = "No activity recorded yet",
                            color = Color.White.copy(alpha = 0.60f),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Steps: $sensorSteps",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Calories burned: ${calories.toInt()} kcal",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }
        }



        item {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onBmiClick()
                    },
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Card(
                        modifier = Modifier.size(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF29233D)
                        )
                    ) {

                        Icon(
                            imageVector = Icons.Default.Speed,
                            contentDescription = "BMI",
                            tint = PurpleColor,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(13.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {

                        Text(
                            text = "BMI Calculator",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Open BMI Calculator",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.65f)
                        )
                    }
                }
            }
        }



        item {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onWorkoutClick()
                    },
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Card(
                        modifier = Modifier.size(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF203A35)
                        )
                    ) {

                        Icon(
                            imageVector = Icons.Default.FitnessCenter,
                            contentDescription = "Workout",
                            tint = Color(0xFF55D6A5),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(13.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {

                        Text(
                            text = "Train Muscles",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Choose a muscle and explore exercises.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.65f)
                        )
                    }
                }
            }
        }



        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}




@Composable
fun ActivityPieChart(
    steps: Float,
    calories: Float,
    modifier: Modifier = Modifier
) {

    val total = steps + calories

    if (total <= 0f) return

    val stepsAngle = (steps / total) * 360f
    val caloriesAngle = (calories / total) * 360f

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {

            val strokeWidth = 45.dp.toPx()
            val diameter = size.minDimension * 0.75f

            val topLeft = androidx.compose.ui.geometry.Offset(
                x = (size.width - diameter) / 2f,
                y = (size.height - diameter) / 2f
            )

            val chartSize = androidx.compose.ui.geometry.Size(
                diameter,
                diameter
            )



            drawArc(
                color = BlueColor,
                startAngle = -90f,
                sweepAngle = stepsAngle,
                useCenter = false,
                topLeft = topLeft,
                size = chartSize,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = strokeWidth,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            )


            drawArc(
                color = PurpleColor,
                startAngle = -90f + stepsAngle,
                sweepAngle = caloriesAngle,
                useCenter = false,
                topLeft = topLeft,
                size = chartSize,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = strokeWidth,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))



        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {



            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Spacer(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            BlueColor,
                            RoundedCornerShape(3.dp)
                        )
                )

                Spacer(modifier = Modifier.width(6.dp))

                Column {

                    Text(
                        text = "Steps",
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "${steps.toInt()}",
                        color = Color.White.copy(alpha = 0.60f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }



            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Spacer(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            PurpleColor,
                            RoundedCornerShape(3.dp)
                        )
                )

                Spacer(modifier = Modifier.width(6.dp))

                Column {

                    Text(
                        text = "Calories",
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "${calories.toInt()} kcal",
                        color = Color.White.copy(alpha = 0.60f),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}