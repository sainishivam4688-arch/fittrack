package com.example.fittrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.model.RoutineExercise
import com.example.fittrack.model.RoutineSet

private val Blue = Color(0xFF4D9EFF)
private val DarkBackground = Color(0xFF101010)
private val CardBackground = Color(0xFF202020)

@Composable
fun CreateRoutineScreen(
    exercises: List<RoutineExercise>,
    onAddExercise: () -> Unit,
    onRemoveExercise: (Int) -> Unit,
    onUpdateExercise: (RoutineExercise) -> Unit,
    onCancel: () -> Unit,
    onSave: (String) -> Unit,
    initialTitle: String = "",
    isEditing: Boolean = false
) {

    var title by remember(initialTitle) {
        mutableStateOf(initialTitle)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)

    ) {



        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(Color(0xFF1D1D1D))
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            TextButton(onClick = onCancel) {
                Text(
                    text = "Cancel",
                    color = Color.LightGray,
                    fontSize = 15.sp
                )
            }

            Text(
                text = if (isEditing) "Edit Routine" else "Create Routine",
                color = Color.White,
                fontSize = 18.sp
            )

            TextButton(
                enabled = title.isNotBlank() && exercises.isNotEmpty(),
                onClick = {
                    onSave(title.trim())
                }
            ) {
                Text(
                    text = "Save",
                    color = if (
                        title.isNotBlank() && exercises.isNotEmpty()
                    ) Blue else Color.Gray,
                    fontSize = 15.sp
                )
            }
        }


        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                text = "Routine Title",
                color = Color.White,
                fontSize = 17.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = {
                    Text("Enter routine name")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Blue,
                    unfocusedBorderColor = Color.Gray,
                    cursorColor = Blue
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Selected Exercises",
                color = Color.White,
                fontSize = 19.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (exercises.isEmpty()) {
                Text(
                    text = "No exercises added yet.",
                    color = Color.Gray
                )
            } else {
                exercises.forEach { exercise ->

                    ExerciseWorkoutCard(
                        exercise = exercise,
                        onUpdate = onUpdateExercise,
                        onRemove = {
                            onRemoveExercise(exercise.id)
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            OutlinedButton(
                onClick = onAddExercise,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    tint = Blue
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Add Exercise",
                    color = Blue
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun ExerciseWorkoutCard(
    exercise: RoutineExercise,
    onUpdate: (RoutineExercise) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = exercise.name,
                    color = Color.White,
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f)
                )

                IconButton(onClick = onRemove) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Remove exercise",
                        tint = Color.Red
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            exercise.sets.forEachIndexed { index, set ->

                SetInput(
                    setNumber = index + 1,
                    set = set,
                    onUpdate = { updatedSet ->

                        val updatedSets =
                            exercise.sets.toMutableList()

                        updatedSets[index] = updatedSet

                        onUpdate(
                            exercise.copy(sets = updatedSets)
                        )
                    },
                    onDelete = {
                        if (exercise.sets.size > 1) {

                            val updatedSets =
                                exercise.sets.filterIndexed { i, _ ->
                                    i != index
                                }

                            onUpdate(
                                exercise.copy(sets = updatedSets)
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

            TextButton(
                onClick = {
                    val newSet = RoutineSet(
                        id = (exercise.sets.maxOfOrNull { it.id } ?: 0) + 1
                    )

                    onUpdate(
                        exercise.copy(
                            sets = exercise.sets + newSet
                        )
                    )
                }
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    tint = Blue
                )

                Text(
                    text = "Add Set",
                    color = Blue
                )
            }
        }
    }
}

@Composable
fun SetInput(
    setNumber: Int,
    set: RoutineSet,
    onUpdate: (RoutineSet) -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "Set $setNumber",
            color = Color.White,
            modifier = Modifier.width(55.dp)
        )

        OutlinedTextField(
            value = set.weight,
            onValueChange = {
                onUpdate(set.copy(weight = it))
            },
            label = {
                Text("KG")
            },
            modifier = Modifier.weight(1f),
            singleLine = true
        )

        Spacer(modifier = Modifier.width(8.dp))

        OutlinedTextField(
            value = set.reps,
            onValueChange = {
                onUpdate(set.copy(reps = it))
            },
            label = {
                Text("REPS")
            },
            modifier = Modifier.weight(1f),
            singleLine = true
        )

        IconButton(onClick = onDelete) {
            Icon(
                Icons.Default.Delete,
                contentDescription = "Delete set",
                tint = Color.Gray
            )
        }
    }
}
