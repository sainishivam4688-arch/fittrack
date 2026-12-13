package com.example.fittrack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

import com.example.fittrack.R
import com.example.fittrack.data.RoutineDatabase
import com.example.fittrack.data.RoutineEntity

@Composable
fun MuscleTrainingScreen(
    onMuscleClick: (String) -> Unit,
    onMakeWorkout: () -> Unit,
    onEditRoutine: (Int) -> Unit,
    refreshKey: Int
) {

    var showMuscleGroups by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    val database = remember {
        RoutineDatabase.getDatabase(context)
    }

    val scope = rememberCoroutineScope()

    var savedRoutines by remember {
        mutableStateOf<List<RoutineEntity>>(emptyList())
    }



    LaunchedEffect(refreshKey, showMuscleGroups) {

        if (showMuscleGroups) {
            savedRoutines =
                database.routineDao().getAllRoutines()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0D12))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        if (!showMuscleGroups) {

            Text(
                text = "Workout",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )


            Button(
                onClick = onMakeWorkout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1D1D1F)
                )
            ) {
                Text(
                    text = "Make Workout",
                    color = Color.White,
                    fontSize = 19.sp
                )
            }



            Button(
                onClick = {
                    showMuscleGroups = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1D1D1F)
                )
            ) {
                Text(
                    text = "Find Workout",
                    color = Color.White,
                    fontSize = 19.sp
                )
            }

        } else {



            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(
                    onClick = {
                        showMuscleGroups = false
                    }
                ) {
                    Text(
                        text = "Back",
                        color = Color(0xFF4D9EFF)
                    )
                }

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Text(
                    text = "Find Workout",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "My Saved Workouts",
                color = Color(0xFF4D9EFF),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            if (savedRoutines.isEmpty()) {

                Text(
                    text = "You haven't created any workouts yet.",
                    color = Color.Gray,
                    fontSize = 15.sp
                )

            } else {

                savedRoutines.forEach { routine ->

                    SavedRoutineCard(
                        routine = routine,

                        onEdit = {
                            onEditRoutine(routine.id)
                        },

                        onDelete = {

                            scope.launch {

                                database.routineDao()
                                    .deleteCompleteRoutine(routine.id)

                                savedRoutines =
                                    database.routineDao()
                                        .getAllRoutines()
                            }
                        }
                    )
                }
            }

            HorizontalDivider(
                color = Color.DarkGray,
                thickness = 1.dp
            )



            Text(
                text = "Workout Categories",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            WorkoutCard(
                title = "Chest + Triceps",
                imageRes = R.drawable.chest_triceps,
                onClick = {
                    onMuscleClick("Chest + Triceps")
                }
            )

            WorkoutCard(
                title = "Back + Biceps",
                imageRes = R.drawable.back_biceps,
                onClick = {
                    onMuscleClick("Back + Biceps")
                }
            )

            WorkoutCard(
                title = "Shoulders + Legs",
                imageRes = R.drawable.shoulders_legs,
                onClick = {
                    onMuscleClick("Shoulders + Legs")
                }
            )
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}




@Composable
fun SavedRoutineCard(
    routine: RoutineEntity,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1D1D1F)
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = routine.title,
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(5.dp)
                )

                Text(
                    text = "Your saved workout",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }



            Button(
                onClick = onEdit,
                contentPadding = PaddingValues(
                    horizontal = 12.dp,
                    vertical = 8.dp
                ),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF078BFA)
                )
            ) {
                Text(
                    text = "Edit",
                    color = Color.White
                )
            }

            Spacer(
                modifier = Modifier.width(8.dp)
            )



            Button(
                onClick = onDelete,
                contentPadding = PaddingValues(
                    horizontal = 12.dp,
                    vertical = 8.dp
                ),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text(
                    text = "Delete",
                    color = Color.White
                )
            }
        }
    }
}




@Composable
fun WorkoutCard(
    title: String,
    imageRes: Int,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Text(
                text = title,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            )
        }
    }
}