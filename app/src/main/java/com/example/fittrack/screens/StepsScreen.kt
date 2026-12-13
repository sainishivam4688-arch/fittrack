package com.example.fittrack.screens

import android.content.Context
import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.utils.StepCounter
import com.example.fittrack.utils.StepHistory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.runtime.collectAsState

@Composable
fun StepsScreen() {

    val context = androidx.compose.ui.platform.LocalContext.current

    val stepCounter = remember {
        StepCounter(context)
    }

    val history = remember {
        StepHistory(context)
    }

    val todaySteps = stepCounter.steps.value
    val todayCalories = stepCounter.calories.value

    val historyData = remember {
        history.getHistory()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0D12))
            .padding(16.dp)
    ) {

        Text(
            text = "Steps",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(4.dp)
        )

        Text(
            text = "Your daily activity",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {


            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF171A22)
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.DirectionsWalk,
                        contentDescription = "Steps",
                        tint = Color(0xFF4D9EFF)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = todaySteps.toString(),
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Today's steps",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }



            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF171A22)
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Calories",
                        tint = Color(0xFF8570E8)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "${todayCalories.toInt()}",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Today's calories",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }


        Spacer(
            modifier = Modifier.height(20.dp)
        )



        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF171A22)
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Daily Activity",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = "Steps and calories",
                    color = Color.Gray,
                    fontSize = 13.sp
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )


                ActivityBarGraph(
                    data = historyData
                )


                Spacer(
                    modifier = Modifier.height(16.dp)
                )



                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .width(12.dp)
                                .height(12.dp)
                                .background(
                                    Color(0xFF4D9EFF),
                                    RoundedCornerShape(4.dp)
                                )
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            text = "Steps",
                            color = Color.White,
                            fontSize = 12.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(20.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .width(12.dp)
                                .height(12.dp)
                                .background(
                                    Color(0xFF8570E8),
                                    RoundedCornerShape(4.dp)
                                )
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            text = "Calories",
                            color = Color.White,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}



@Composable
fun ActivityBarGraph(
    data: List<com.example.fittrack.utils.DailyActivity>
) {

    if (data.isEmpty()) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "No previous activity data yet",
                color = Color.Gray,
                fontSize = 14.sp
            )
        }

        return
    }



    val recentData =
        data.takeLast(7)


    val maxSteps =
        recentData.maxOfOrNull {
            it.steps
        }?.coerceAtLeast(1)
            ?: 1


    val maxCalories =
        recentData.maxOfOrNull {
            it.calories
        }?.coerceAtLeast(1)
            ?: 1


    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {

        val graphHeight =
            size.height - 35.dp.toPx()

        val groupWidth =
            size.width / recentData.size

        val barWidth =
            groupWidth * 0.22f


        recentData.forEachIndexed { index, day ->

            val centerX =
                groupWidth * index +
                        groupWidth / 2f



            val stepHeight =
                (day.steps.toFloat() / maxSteps) *
                        graphHeight


            drawRoundRect(
                color = Color(0xFF4D9EFF),
                topLeft = Offset(
                    centerX - barWidth - 2.dp.toPx(),
                    graphHeight - stepHeight
                ),
                size = androidx.compose.ui.geometry.Size(
                    barWidth,
                    stepHeight
                ),
                cornerRadius =
                    androidx.compose.ui.geometry.CornerRadius(
                        6.dp.toPx(),
                        6.dp.toPx()
                    )
            )


            val stepLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.WHITE
                textSize = 8.sp.toPx()
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.create(
                    android.graphics.Typeface.DEFAULT,
                    android.graphics.Typeface.BOLD
                )
            }
            drawContext.canvas.nativeCanvas.save()
            drawContext.canvas.nativeCanvas.rotate(
                -90f,
                centerX - barWidth / 2f - 2.dp.toPx(),
                graphHeight - stepHeight / 2f
            )
            drawContext.canvas.nativeCanvas.drawText(
                day.steps.toString(),
                centerX - barWidth / 2f - 2.dp.toPx(),
                graphHeight - stepHeight / 2f + stepLabelPaint.textSize / 3f,
                stepLabelPaint
            )
            drawContext.canvas.nativeCanvas.restore()



            val calorieHeight =
                (day.calories.toFloat() / maxCalories) *
                        graphHeight


            drawRoundRect(
                color = Color(0xFF8570E8),
                topLeft = Offset(
                    centerX + 2.dp.toPx(),
                    graphHeight - calorieHeight
                ),
                size = androidx.compose.ui.geometry.Size(
                    barWidth,
                    calorieHeight
                ),
                cornerRadius =
                    androidx.compose.ui.geometry.CornerRadius(
                        6.dp.toPx(),
                        6.dp.toPx()
                    )
            )


            val calorieLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = android.graphics.Color.WHITE
                textSize = 8.sp.toPx()
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.create(
                    android.graphics.Typeface.DEFAULT,
                    android.graphics.Typeface.BOLD
                )
            }
            drawContext.canvas.nativeCanvas.save()
            drawContext.canvas.nativeCanvas.rotate(
                -90f,
                centerX + barWidth / 2f + 2.dp.toPx(),
                graphHeight - calorieHeight / 2f
            )
            drawContext.canvas.nativeCanvas.drawText(
                day.calories.toInt().toString(),
                centerX + barWidth / 2f + 2.dp.toPx(),
                graphHeight - calorieHeight / 2f + calorieLabelPaint.textSize / 3f,
                calorieLabelPaint
            )
            drawContext.canvas.nativeCanvas.restore()
        }



        drawLine(
            color = Color.DarkGray,
            start = Offset(
                0f,
                graphHeight
            ),
            end = Offset(
                size.width,
                graphHeight
            ),
            strokeWidth = 1.dp.toPx()
        )
    }



    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        recentData.forEach { day ->

            Text(
                text = formatDate(day.date),
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}



private fun formatDate(
    date: String
): String {

    return try {

        val input =
            SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.US
            )

        val output =
            SimpleDateFormat(
                "dd/MM",
                Locale.US
            )

        val parsedDate =
            input.parse(date)

        output.format(
            parsedDate ?: Date()
        )

    } catch (e: Exception) {

        date
    }
}