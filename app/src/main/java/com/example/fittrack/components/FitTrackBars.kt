package com.example.fittrack.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.fittrack.navigation.Screen
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.toRoute

//sara nav bar ka kaam yaha kiya hu

@Composable
fun FitTrackBottomBar(
    navController: NavHostController,
    currentScreen: Screen
) {
    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentDestination =
        navBackStackEntry?.destination

    NavigationBar {

        // HOME ke part ha
        NavigationBarItem(
            selected = currentScreen == Screen.Home,
            onClick = {
                navController.navigate(Screen.Home) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home"
                )
            },
            label = {
                Text("Home")
            }
        )
        // steps screen ka nav bar ka icon or scren

        NavigationBarItem(
            selected = currentDestination
                ?.hierarchy
                ?.any {
                    it.hasRoute<Screen.Steps>()
                } == true,

            onClick = {
                navController.navigate(Screen.Steps) {
                    popUpTo(Screen.Home) {
                        saveState = true
                    }

                    launchSingleTop = true
                    restoreState = true
                }
            },

            icon = {
                Icon(
                    imageVector = Icons.Default.DirectionsWalk,
                    contentDescription = "Steps"
                )
            },

            label = {
                Text("Steps")
            }
        )

        // BMI nav bar ka icon or scren
        NavigationBarItem(
            selected = currentScreen == Screen.Bmi,
            onClick = {
                navController.navigate(Screen.Bmi) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.MonitorWeight,
                    contentDescription = "BMI"
                )
            },
            label = {
                Text("BMI")
            }
        )

        // WORKOUT  nav bar ka icon or scren
        NavigationBarItem(
            selected = currentScreen == Screen.MuscleTraining,
            onClick = {
                navController.navigate(Screen.MuscleTraining) {
                    launchSingleTop = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.FitnessCenter,
                    contentDescription = "Workout"
                )
            },
            label = {
                Text("Workout")
            }
        )
    }
}