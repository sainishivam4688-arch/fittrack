package com.example.fittrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NoteAdd
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.model.RoutineExercise

private val RoutineBlue = Color(0xFF078BFA)
private val RoutineDark = Color(0xFF1D1D1F)
private val RoutineGray = Color(0xFF85888D)




@Composable
fun WorkoutRoutineScreen(
    onCancel: () -> Unit,
    onSave: (String) -> Unit,
    onAddExercise: () -> Unit,
    exercises: List<RoutineExercise> = emptyList()
) {

    var routineTitle by remember {
        mutableStateOf("")
    }

    var showHelp by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp)
                .background(RoutineDark)
                .padding(horizontal = 16.dp),

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            TextButton(
                onClick = onCancel
            ) {
                Text(
                    text = "Cancel",
                    color = RoutineBlue,
                    fontSize = 18.sp
                )
            }

            Text(
                text = "Create Routine",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )

            Button(
                onClick = {
                    if (routineTitle.isNotBlank()) {
                        onSave(routineTitle.trim())
                    }
                },

                enabled = routineTitle.isNotBlank(),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = RoutineBlue,
                    disabledContainerColor = Color(0xFF85888D)
                )
            ) {

                Text(
                    text = "Save",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
        }




        if (showHelp) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFED99))
                    .padding(
                        start = 20.dp,
                        end = 12.dp,
                        top = 16.dp,
                        bottom = 16.dp
                    ),

                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "You're creating a Routine. Tap for help...",
                    color = Color.Black,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )

                IconButton(
                    onClick = {
                        showHelp = false
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = Color.Black
                    )
                }
            }
        }




        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .padding(top = 42.dp)
        ) {

            BasicTextField(
                value = routineTitle,

                onValueChange = {
                    routineTitle = it
                },

                singleLine = true,

                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Medium
                ),

                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences
                ),

                decorationBox = { innerTextField ->

                 Box {

                        if (routineTitle.isEmpty()) {

                            Text(
                                text = "Routine title",
                                color = RoutineGray,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        innerTextField()
                    }
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            HorizontalDivider(
                color = Color(0xFF292929),
                thickness = 1.dp
            )
        }




        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp)
        ) {

            if (exercises.isEmpty()) {



                Spacer(modifier = Modifier.height(145.dp))

                Icon(
                    imageVector = Icons.Default.FitnessCenter,
                    contentDescription = "Workout",
                    tint = RoutineGray,
                    modifier = Modifier
                        .size(54.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(45.dp))

                Text(
                    text = "Get started by adding an exercise to your routine.",
                    color = RoutineGray,
                    fontSize = 17.sp,
                    lineHeight = 25.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

            } else {



                Spacer(modifier = Modifier.height(30.dp))

                exercises.forEach { exercise ->

                    ExerciseWorkoutCard(
                        exercise = exercise
                    )

                    Spacer(modifier = Modifier.height(25.dp))
                }
            }

            Spacer(modifier = Modifier.height(25.dp))




            Button(
                onClick = onAddExercise,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),

                shape = RoundedCornerShape(15.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = RoutineBlue
                )
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Exercise",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Add exercise",
                    color = Color.White,
                    fontSize = 19.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}




@Composable
fun ExerciseWorkoutCard(
    exercise: RoutineExercise
) {

    var setCount by remember {
        mutableIntStateOf(1)
    }

    Column {



        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.FitnessCenter,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(42.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = exercise.name,
                color = RoutineBlue,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More",
                tint = Color.White
            )
        }


        Spacer(modifier = Modifier.height(18.dp))



        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = {},

                colors = ButtonDefaults.buttonColors(
                    containerColor = RoutineDark
                ),

                shape = RoundedCornerShape(14.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.Timer,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(7.dp))

                Text("Rest: OFF")
            }


            Button(
                onClick = {},

                colors = ButtonDefaults.buttonColors(
                    containerColor = RoutineDark
                ),

                shape = RoundedCornerShape(14.dp)
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.NoteAdd,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(7.dp))

                Text("Note")
            }
        }


        Spacer(modifier = Modifier.height(22.dp))




        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "SET",
                color = RoutineGray,
                modifier = Modifier.weight(0.7f)
            )

            Text(
                text = "KG",
                color = RoutineGray,
                modifier = Modifier.weight(2f)
            )

            Text(
                text = "REPS",
                color = RoutineGray,
                modifier = Modifier.weight(2f)
            )
        }


        Spacer(modifier = Modifier.height(12.dp))



        repeat(setCount) { index ->

            key(index) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp),

                    verticalAlignment = Alignment.CenterVertically,

                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {



                    Box(
                        modifier = Modifier
                            .weight(0.7f)
                            .fillMaxHeight()
                            .background(
                                RoutineDark,
                                RoundedCornerShape(12.dp)
                            ),

                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "${index + 1}",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }




                    SetInput(
                        modifier = Modifier.weight(2f)
                    )



                    SetInput(
                        modifier = Modifier.weight(2f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }




        Button(
            onClick = {
                setCount++
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),

            shape = RoundedCornerShape(15.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = RoutineDark
            )
        ) {

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Add Set",
                fontSize = 18.sp,
                color = Color.White
            )
        }
    }
}




@Composable
private fun SetInput(
    modifier: Modifier = Modifier
) {

    var value by remember {
        mutableStateOf("")
    }

    OutlinedTextField(
        value = value,

        onValueChange = {
            value = it.filter { char ->
                char.isDigit()
            }
        },

        modifier = modifier.fillMaxHeight(),

        placeholder = {

            Text(
                text = "-",
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        },

        singleLine = true,

        shape = RoundedCornerShape(12.dp),

        textStyle = TextStyle(
            color = Color.White,
            textAlign = TextAlign.Center
        ),

        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.DarkGray,
            unfocusedBorderColor = Color(0xFF333333),
            cursorColor = RoutineBlue
        )
    )
}
