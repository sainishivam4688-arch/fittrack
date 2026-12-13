package com.example.fittrack.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fittrack.data.ExerciseToSave
import com.example.fittrack.data.RoutineDatabase
import com.example.fittrack.data.SetToSave
import com.example.fittrack.model.RoutineExercise
import com.example.fittrack.model.RoutineSet
import com.example.fittrack.screens.AddExerciseScreen
import com.example.fittrack.screens.CreateRoutineScreen
import kotlinx.coroutines.launch

@Composable
fun RoutineFlow(
    onFinished: () -> Unit,
    routineId: Int? = null
) {

    val navController = rememberNavController()
    val context = LocalContext.current

    val database = remember {
        RoutineDatabase.getDatabase(context)
    }

    val scope = rememberCoroutineScope()

    val exercises = remember {
        mutableStateListOf<RoutineExercise>()
    }

    var routineTitle by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(routineId != null)
    }



    LaunchedEffect(routineId) {

        if (routineId != null) {

            try {

                val savedRoutine =
                    database.routineDao().getRoutineForEditing(routineId)

                if (savedRoutine != null) {

                    routineTitle = savedRoutine.title

                    exercises.clear()

                    savedRoutine.exercises.forEachIndexed { index, exercise ->

                        exercises.add(
                            RoutineExercise(
                                id = index + 1,
                                name = exercise.name,
                                sets = exercise.sets.mapIndexed { setIndex, set ->

                                    RoutineSet(
                                        id = setIndex + 1,
                                        weight = set.weight,
                                        reps = set.reps
                                    )
                                }
                            )
                        )
                    }

                } else {

                    Toast.makeText(
                        context,
                        "Routine not found",
                        Toast.LENGTH_SHORT
                    ).show()

                    onFinished()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    context,
                    "Could not load routine: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()

                onFinished()
            }

            isLoading = false
        }
    }

    if (isLoading) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        return
    }

    NavHost(
        navController = navController,
        startDestination = "create_routine"
    ) {

        composable("create_routine") {

            CreateRoutineScreen(

                exercises = exercises,

                initialTitle = routineTitle,

                isEditing = routineId != null,

                onAddExercise = {
                    navController.navigate("add_exercise")
                },

                onRemoveExercise = { id ->

                    exercises.removeAll {
                        it.id == id
                    }
                },

                onUpdateExercise = { updated ->

                    val index = exercises.indexOfFirst {
                        it.id == updated.id
                    }

                    if (index != -1) {
                        exercises[index] = updated
                    }
                },

                onCancel = onFinished,

                onSave = { title ->

                    scope.launch {

                        try {

                            val data = exercises.map { exercise ->

                                ExerciseToSave(
                                    name = exercise.name,

                                    sets = exercise.sets.map { set ->

                                        SetToSave(
                                            weight = set.weight,
                                            reps = set.reps
                                        )
                                    }
                                )
                            }

                            if (routineId == null) {


                                database.routineDao().saveCompleteRoutine(
                                    title = title,
                                    exercises = data
                                )

                            } else {



                                database.routineDao().updateCompleteRoutine(
                                    routineId = routineId,
                                    title = title,
                                    exercises = data
                                )
                            }

                            Toast.makeText(
                                context,
                                if (routineId == null) {
                                    "Routine saved successfully!"
                                } else {
                                    "Routine updated successfully!"
                                },
                                Toast.LENGTH_SHORT
                            ).show()

                            onFinished()

                        } catch (e: Exception) {

                            Toast.makeText(
                                context,
                                "Could not save routine: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            )
        }

        composable("add_exercise") {

            AddExerciseScreen(

                onBack = {
                    navController.popBackStack()
                },

                onAdd = { exerciseName ->

                    val newExercise = RoutineExercise(
                        id = (exercises.maxOfOrNull { it.id } ?: 0) + 1,
                        name = exerciseName,
                        sets = listOf(
                            RoutineSet(id = 1)
                        )
                    )

                    exercises.add(newExercise)

                    navController.popBackStack()
                }
            )
        }
    }
}