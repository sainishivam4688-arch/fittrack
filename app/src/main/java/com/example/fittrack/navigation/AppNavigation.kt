package com.example.fittrack.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

import com.example.fittrack.screens.HomeScreen
import com.example.fittrack.screens.BmiScreen
import com.example.fittrack.screens.DietScreen
import com.example.fittrack.screens.StepsScreen
import com.example.fittrack.screens.MuscleTrainingScreen
import com.example.fittrack.screens.ExerciseListScreen

import com.example.fittrack.model.RoutineExercise
import com.example.fittrack.model.RoutineSet

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    var selectedRoutineId by remember {
        mutableStateOf<Int?>(null)
    }

    var routineRefreshKey by remember {
        mutableIntStateOf(0)
    }

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentDestination =
        backStackEntry?.destination

    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor = Color(0xFF171A22)
            ) {



                NavigationBarItem(
                    selected =
                        currentDestination
                            ?.hasRoute<Screen.Home>() == true,

                    onClick = {
                        navController.navigate(Screen.Home) {
                            launchSingleTop = true
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                            restoreState = true
                        }
                    },

                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },

                    label = {
                        Text("Home")
                    },

                    colors = navigationColors()
                )



                NavigationBarItem(
                    selected =
                        currentDestination
                            ?.hasRoute<Screen.Diet>() == true,

                    onClick = {
                        navController.navigate(Screen.Diet) {
                            launchSingleTop = true
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                        }
                    },

                    icon = {
                        Icon(
                            Icons.Default.Restaurant,
                            contentDescription = "Diet"
                        )
                    },

                    label = {
                        Text("Diet")
                    },

                    colors = navigationColors()
                )



                NavigationBarItem(
                    selected =
                        currentDestination
                            ?.hasRoute<Screen.MuscleTraining>() == true,

                    onClick = {
                        navController.navigate(Screen.MuscleTraining) {
                            launchSingleTop = true
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                        }
                    },

                    icon = {
                        Icon(
                            Icons.Default.FitnessCenter,
                            contentDescription = "Workout"
                        )
                    },

                    label = {
                        Text("Workout")
                    },

                    colors = navigationColors()
                )



                NavigationBarItem(
                    selected =
                        currentDestination
                            ?.hasRoute<Screen.Steps>() == true,

                    onClick = {
                        navController.navigate(Screen.Steps) {
                            launchSingleTop = true
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                        }
                    },

                    icon = {
                        Icon(
                            Icons.Default.DirectionsWalk,
                            contentDescription = "Steps"
                        )
                    },

                    label = {
                        Text("Steps")
                    },

                    colors = navigationColors()
                )
            }
        }

    ) { paddingValues ->

        var routineExercises by remember {
            mutableStateOf<List<RoutineExercise>>(emptyList())
        }

        NavHost(
            navController = navController,
            startDestination = Screen.Home,
            modifier = Modifier.padding(paddingValues)
        ) {



            composable<Screen.Home> {

                HomeScreen(

                    onBmiClick = {
                        navController.navigate(Screen.Bmi)
                    },

                    onWorkoutClick = {
                        navController.navigate(Screen.MuscleTraining)
                    }
                )
            }



            composable<Screen.Bmi> {
                BmiScreen()
            }



            composable<Screen.Diet> {
                DietScreen()
            }



            composable<Screen.WorkoutRoutine> {

                RoutineFlow(
                    routineId = selectedRoutineId,

                    onFinished = {

                        selectedRoutineId = null

                        routineRefreshKey++

                        navController.popBackStack()
                    }
                )
            }



            composable<Screen.MuscleTraining> {

                MuscleTrainingScreen(

                    onMuscleClick = { muscleName ->

                        navController.navigate(
                            Exercises(muscleName)
                        )
                    },

                    onMakeWorkout = {

                        selectedRoutineId = null

                        navController.navigate(
                            Screen.WorkoutRoutine
                        )
                    },

                    onEditRoutine = { routineId ->

                        selectedRoutineId = routineId

                        navController.navigate(
                            Screen.WorkoutRoutine
                        )
                    },

                    refreshKey = routineRefreshKey
                )
            }



            composable<Exercises> { backStackEntry ->

                val exerciseRoute =
                    backStackEntry.toRoute<Exercises>()

                ExerciseListScreen(

                    muscleName = exerciseRoute.muscleName,

                    onCancel = {
                        navController.popBackStack()
                    },

                    onCreate = { selectedExercises ->

                        val startingId =
                            (routineExercises.maxOfOrNull { it.id } ?: 0) + 1

                        val newExercises =
                            selectedExercises.mapIndexed { index, exercise ->

                                RoutineExercise(
                                    id = startingId + index,
                                    name = exercise.name,
                                    sets = listOf(
                                        RoutineSet(id = 1)
                                    )
                                )
                            }

                        routineExercises =
                            routineExercises + newExercises

                        navController.popBackStack()
                    }
                )
            }



            composable<Screen.Steps> {
                StepsScreen()
            }
        }
    }
}



@Composable
private fun navigationColors() =
    NavigationBarItemDefaults.colors(

        selectedIconColor = Color.White,
        selectedTextColor = Color.White,

        unselectedIconColor = Color.Gray,
        unselectedTextColor = Color.Gray,

        indicatorColor = Color(0xFF303B70)
    )