package com.example.fittrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Serializable

private val Blue = Color(0xFF078BFA)
private val DarkGray = Color(0xFF1D1D1F)

@Serializable
data class ExerciseItem(
    val name: String,
    val muscle: String,
    val equipment: String
)


private val exerciseList = listOf(
    ExerciseItem("Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Bench Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Bench Press (Smith Machine)", "Chest", "Smith Machine"),
    ExerciseItem("Bench Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Incline Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Incline Bench Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Incline Bench Press (Smith Machine)", "Chest", "Smith Machine"),
    ExerciseItem("Incline Bench Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Decline Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Decline Bench Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Decline Bench Press (Smith Machine)", "Chest", "Smith Machine"),
    ExerciseItem("Chest Fly (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Chest Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Chest Fly (Machine)", "Chest", "Machine"),
    ExerciseItem("Incline Chest Fly (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Incline Chest Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Decline Chest Fly (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Decline Chest Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Cable Crossover (Cable High-to-Low)", "Chest", "Cable High-to-Low"),
    ExerciseItem("Cable Crossover (Cable Low-to-High)", "Chest", "Cable Low-to-High"),
    ExerciseItem("Cable Crossover (Cable Mid)", "Chest", "Cable Mid"),
    ExerciseItem("Chest Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Chest Press (Plate-Loaded Machine)", "Chest", "Plate-Loaded Machine"),
    ExerciseItem("Chest Press (Single-Arm Machine)", "Chest", "Single-Arm Machine"),
    ExerciseItem("Push-Up (Bodyweight)", "Chest", "Bodyweight"),
    ExerciseItem("Push-Up (Weighted)", "Chest", "Weighted"),
    ExerciseItem("Push-Up (Resistance Band)", "Chest", "Resistance Band"),
    ExerciseItem("Chest Dip (Bodyweight)", "Chest", "Bodyweight"),
    ExerciseItem("Chest Dip (Assisted Machine)", "Chest", "Assisted Machine"),
    ExerciseItem("Chest Dip (Weighted)", "Chest", "Weighted"),
    ExerciseItem("Pullover (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Pullover (Cable)", "Chest", "Cable"),
    ExerciseItem("Pullover (Machine)", "Chest", "Machine"),
    ExerciseItem("Squeeze Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Hex Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Floor Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Floor Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Landmine Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Lat Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Lat Pulldown (Machine)", "Back", "Machine"),
    ExerciseItem("Lat Pulldown (Close-Grip Cable)", "Back", "Close-Grip Cable"),
    ExerciseItem("Lat Pulldown (Wide-Grip Cable)", "Back", "Wide-Grip Cable"),
    ExerciseItem("Pull-Up (Bodyweight)", "Back", "Bodyweight"),
    ExerciseItem("Pull-Up (Assisted Machine)", "Back", "Assisted Machine"),
    ExerciseItem("Pull-Up (Weighted)", "Back", "Weighted"),
    ExerciseItem("Chin-Up (Bodyweight)", "Back", "Bodyweight"),
    ExerciseItem("Chin-Up (Assisted Machine)", "Back", "Assisted Machine"),
    ExerciseItem("Chin-Up (Weighted)", "Back", "Weighted"),
    ExerciseItem("Bent-Over Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Bent-Over Row (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("Chest-Supported Row (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("Chest-Supported Row (Machine)", "Back", "Machine"),
    ExerciseItem("Seated Cable Row (Cable)", "Back", "Cable"),
    ExerciseItem("Seated Cable Row (Close-Grip Cable)", "Back", "Close-Grip Cable"),
    ExerciseItem("Seated Cable Row (Wide-Grip Cable)", "Back", "Wide-Grip Cable"),
    ExerciseItem("One-Arm Row (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("One-Arm Row (Cable)", "Back", "Cable"),
    ExerciseItem("One-Arm Row (Machine)", "Back", "Machine"),
    ExerciseItem("T-Bar Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("T-Bar Row (Machine)", "Back", "Machine"),
    ExerciseItem("T-Bar Row (Chest-Supported Machine)", "Back", "Chest-Supported Machine"),
    ExerciseItem("Pendlay Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Inverted Row (Bodyweight)", "Back", "Bodyweight"),
    ExerciseItem("Inverted Row (Smith Machine)", "Back", "Smith Machine"),
    ExerciseItem("Straight-Arm Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Straight-Arm Pulldown (Rope Cable)", "Back", "Rope Cable"),
    ExerciseItem("Rack Pull (Barbell)", "Back", "Barbell"),
    ExerciseItem("Deadlift (Barbell)", "Back", "Barbell"),
    ExerciseItem("Deadlift (Trap Bar)", "Back", "Trap Bar"),
    ExerciseItem("Deadlift (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("Romanian Deadlift (Barbell)", "Back", "Barbell"),
    ExerciseItem("Romanian Deadlift (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("Back Extension (Bodyweight)", "Back", "Bodyweight"),
    ExerciseItem("Back Extension (Weighted)", "Back", "Weighted"),
    ExerciseItem("Back Extension (Machine)", "Back", "Machine"),
    ExerciseItem("Overhead Press (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Overhead Press (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Overhead Press (Smith Machine)", "Shoulders", "Smith Machine"),
    ExerciseItem("Arnold Press (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Shoulder Press (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Shoulder Press (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Lateral Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Lateral Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Lateral Raise (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Front Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Front Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Front Raise (Plate)", "Shoulders", "Plate"),
    ExerciseItem("Rear Delt Fly (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Rear Delt Fly (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Rear Delt Fly (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Face Pull (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Face Pull (Rope Cable)", "Shoulders", "Rope Cable"),
    ExerciseItem("Upright Row (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Upright Row (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Upright Row (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Shrug (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Shrug (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Shrug (Smith Machine)", "Shoulders", "Smith Machine"),
    ExerciseItem("Landmine Shoulder Press (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Y Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Y Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Reverse Pec Deck (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Lu Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Scaption Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Scaption Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Biceps Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("Biceps Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Biceps Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Biceps Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Biceps Curl (Machine)", "Biceps", "Machine"),
    ExerciseItem("Hammer Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Hammer Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Hammer Curl (Rope Cable)", "Biceps", "Rope Cable"),
    ExerciseItem("Preacher Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Preacher Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Preacher Curl (Machine)", "Biceps", "Machine"),
    ExerciseItem("Concentration Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Incline Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Spider Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Spider Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Reverse Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("Reverse Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Reverse Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Zottman Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Bayesian Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Drag Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("Drag Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Cross-Body Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("High Cable Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Triceps Pushdown (Cable)", "Triceps", "Cable"),
    ExerciseItem("Triceps Pushdown (Rope Cable)", "Triceps", "Rope Cable"),
    ExerciseItem("Triceps Pushdown (Straight-Bar Cable)", "Triceps", "Straight-Bar Cable"),
    ExerciseItem("Overhead Triceps Extension (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Overhead Triceps Extension (Cable)", "Triceps", "Cable"),
    ExerciseItem("Overhead Triceps Extension (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("Skull Crusher (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("Skull Crusher (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Close-Grip Bench Press (Barbell)", "Triceps", "Barbell"),
    ExerciseItem("Close-Grip Bench Press (Smith Machine)", "Triceps", "Smith Machine"),
    ExerciseItem("Triceps Kickback (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Triceps Kickback (Cable)", "Triceps", "Cable"),
    ExerciseItem("JM Press (Barbell)", "Triceps", "Barbell"),
    ExerciseItem("JM Press (Smith Machine)", "Triceps", "Smith Machine"),
    ExerciseItem("Bench Dip (Bodyweight)", "Triceps", "Bodyweight"),
    ExerciseItem("Bench Dip (Weighted)", "Triceps", "Weighted"),
    ExerciseItem("Diamond Push-Up (Bodyweight)", "Triceps", "Bodyweight"),
    ExerciseItem("Lying Triceps Extension (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("Lying Triceps Extension (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Single-Arm Pushdown (Cable)", "Triceps", "Cable"),
    ExerciseItem("Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Front Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Front Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Goblet Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Goblet Squat (Kettlebell)", "Legs", "Kettlebell"),
    ExerciseItem("Hack Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Leg Press (Machine)", "Legs", "Machine"),
    ExerciseItem("Leg Press (Single-Leg Machine)", "Legs", "Single-Leg Machine"),
    ExerciseItem("Leg Extension (Machine)", "Legs", "Machine"),
    ExerciseItem("Walking Lunge (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Walking Lunge (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Walking Lunge (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Reverse Lunge (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Reverse Lunge (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Bulgarian Split Squat (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Bulgarian Split Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Bulgarian Split Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Step-Up (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Step-Up (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Sissy Squat (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Sissy Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Wall Sit (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Wall Sit (Weighted)", "Legs", "Weighted"),
    ExerciseItem("Cyclist Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Cyclist Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Sumo Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Sumo Squat (Kettlebell)", "Legs", "Kettlebell"),
    ExerciseItem("Leg Curl (Lying Machine)", "Hamstrings", "Lying Machine"),
    ExerciseItem("Leg Curl (Seated Machine)", "Hamstrings", "Seated Machine"),
    ExerciseItem("Leg Curl (Standing Machine)", "Hamstrings", "Standing Machine"),
    ExerciseItem("Romanian Deadlift (Barbell)", "Hamstrings", "Barbell"),
    ExerciseItem("Romanian Deadlift (Dumbbell)", "Hamstrings", "Dumbbell"),
    ExerciseItem("Romanian Deadlift (Smith Machine)", "Hamstrings", "Smith Machine"),
    ExerciseItem("Stiff-Leg Deadlift (Barbell)", "Hamstrings", "Barbell"),
    ExerciseItem("Stiff-Leg Deadlift (Dumbbell)", "Hamstrings", "Dumbbell"),
    ExerciseItem("Good Morning (Barbell)", "Hamstrings", "Barbell"),
    ExerciseItem("Good Morning (Smith Machine)", "Hamstrings", "Smith Machine"),
    ExerciseItem("Nordic Hamstring Curl (Bodyweight)", "Hamstrings", "Bodyweight"),
    ExerciseItem("Nordic Hamstring Curl (Assisted)", "Hamstrings", "Assisted"),
    ExerciseItem("Glute-Ham Raise (Bodyweight)", "Hamstrings", "Bodyweight"),
    ExerciseItem("Glute-Ham Raise (Weighted)", "Hamstrings", "Weighted"),
    ExerciseItem("Cable Pull-Through (Cable)", "Hamstrings", "Cable"),
    ExerciseItem("Single-Leg Romanian Deadlift (Dumbbell)", "Hamstrings", "Dumbbell"),
    ExerciseItem("Single-Leg Romanian Deadlift (Kettlebell)", "Hamstrings", "Kettlebell"),
    ExerciseItem("Kettlebell Swing (Kettlebell)", "Hamstrings", "Kettlebell"),
    ExerciseItem("Hip Thrust (Barbell)", "Glutes", "Barbell"),
    ExerciseItem("Hip Thrust (Dumbbell)", "Glutes", "Dumbbell"),
    ExerciseItem("Hip Thrust (Smith Machine)", "Glutes", "Smith Machine"),
    ExerciseItem("Hip Thrust (Machine)", "Glutes", "Machine"),
    ExerciseItem("Glute Bridge (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Glute Bridge (Barbell)", "Glutes", "Barbell"),
    ExerciseItem("Glute Bridge (Dumbbell)", "Glutes", "Dumbbell"),
    ExerciseItem("Cable Kickback (Cable)", "Glutes", "Cable"),
    ExerciseItem("Hip Abduction (Machine)", "Glutes", "Machine"),
    ExerciseItem("Hip Abduction (Cable)", "Glutes", "Cable"),
    ExerciseItem("Hip Abduction (Resistance Band)", "Glutes", "Resistance Band"),
    ExerciseItem("Frog Pump (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Frog Pump (Weighted)", "Glutes", "Weighted"),
    ExerciseItem("Donkey Kick (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Donkey Kick (Cable)", "Glutes", "Cable"),
    ExerciseItem("Fire Hydrant (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Fire Hydrant (Resistance Band)", "Glutes", "Resistance Band"),
    ExerciseItem("Reverse Hyperextension (Machine)", "Glutes", "Machine"),
    ExerciseItem("Reverse Hyperextension (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("45-Degree Hip Extension (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("45-Degree Hip Extension (Weighted)", "Glutes", "Weighted"),
    ExerciseItem("Standing Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Standing Calf Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Standing Calf Raise (Smith Machine)", "Calves", "Smith Machine"),
    ExerciseItem("Seated Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Seated Calf Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Leg Press Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Donkey Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Donkey Calf Raise (Weighted)", "Calves", "Weighted"),
    ExerciseItem("Single-Leg Calf Raise (Bodyweight)", "Calves", "Bodyweight"),
    ExerciseItem("Single-Leg Calf Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Tibialis Raise (Bodyweight)", "Calves", "Bodyweight"),
    ExerciseItem("Tibialis Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Crunch (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Crunch (Cable)", "Abs", "Cable"),
    ExerciseItem("Crunch (Machine)", "Abs", "Machine"),
    ExerciseItem("Reverse Crunch (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Reverse Crunch (Bench)", "Abs", "Bench"),
    ExerciseItem("Hanging Knee Raise (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Hanging Knee Raise (Captain's Chair)", "Abs", "Captain's Chair"),
    ExerciseItem("Hanging Leg Raise (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Cable Crunch (Cable)", "Abs", "Cable"),
    ExerciseItem("Cable Crunch (Rope Cable)", "Abs", "Rope Cable"),
    ExerciseItem("Ab Wheel Rollout (Ab Wheel)", "Abs", "Ab Wheel"),
    ExerciseItem("Plank (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Plank (Weighted)", "Abs", "Weighted"),
    ExerciseItem("Side Plank (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Side Plank (Weighted)", "Abs", "Weighted"),
    ExerciseItem("Decline Sit-Up (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Decline Sit-Up (Weighted)", "Abs", "Weighted"),
    ExerciseItem("V-Up (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Russian Twist (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Russian Twist (Medicine Ball)", "Abs", "Medicine Ball"),
    ExerciseItem("Pallof Press (Cable)", "Abs", "Cable"),
    ExerciseItem("Pallof Press (Resistance Band)", "Abs", "Resistance Band"),
    ExerciseItem("Wrist Curl (Barbell)", "Forearms", "Barbell"),
    ExerciseItem("Wrist Curl (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Wrist Curl (Cable)", "Forearms", "Cable"),
    ExerciseItem("Reverse Wrist Curl (Barbell)", "Forearms", "Barbell"),
    ExerciseItem("Reverse Wrist Curl (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Farmer's Carry (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Farmer's Carry (Kettlebell)", "Forearms", "Kettlebell"),
    ExerciseItem("Farmer's Carry (Trap Bar)", "Forearms", "Trap Bar"),
    ExerciseItem("Dead Hang (Bodyweight)", "Forearms", "Bodyweight"),
    ExerciseItem("Plate Pinch (Weight Plate)", "Forearms", "Weight Plate"),
    ExerciseItem("Wrist Roller (Wrist Roller)", "Forearms", "Wrist Roller"),
    ExerciseItem("Pronation and Supination (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Pronation and Supination (Cable)", "Forearms", "Cable"),
    ExerciseItem("Hip Adduction (Machine)", "Adductors", "Machine"),
    ExerciseItem("Hip Adduction (Cable)", "Adductors", "Cable"),
    ExerciseItem("Hip Adduction (Resistance Band)", "Adductors", "Resistance Band"),
    ExerciseItem("Copenhagen Plank (Bodyweight)", "Adductors", "Bodyweight"),
    ExerciseItem("Standing Cable Adduction (Cable)", "Adductors", "Cable"),
    ExerciseItem("Lateral Lunge (Bodyweight)", "Adductors", "Bodyweight"),
    ExerciseItem("Lateral Lunge (Dumbbell)", "Adductors", "Dumbbell"),
    ExerciseItem("Lateral Lunge (Kettlebell)", "Adductors", "Kettlebell"),
    ExerciseItem("Hip Abduction (Machine)", "Abductors", "Machine"),
    ExerciseItem("Hip Abduction (Cable)", "Abductors", "Cable"),
    ExerciseItem("Hip Abduction (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("Clamshell (Bodyweight)", "Abductors", "Bodyweight"),
    ExerciseItem("Clamshell (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("Lateral Band Walk (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("Standing Cable Abduction (Cable)", "Abductors", "Cable"),
    ExerciseItem("Face Pull (Cable)", "Upper Back", "Cable"),
    ExerciseItem("Face Pull (Rope Cable)", "Upper Back", "Rope Cable"),
    ExerciseItem("Reverse Fly (Dumbbell)", "Upper Back", "Dumbbell"),
    ExerciseItem("Reverse Fly (Cable)", "Upper Back", "Cable"),
    ExerciseItem("Reverse Fly (Machine)", "Upper Back", "Machine"),
    ExerciseItem("Prone Y Raise (Dumbbell)", "Upper Back", "Dumbbell"),
    ExerciseItem("Prone Y Raise (Bodyweight)", "Upper Back", "Bodyweight"),
    ExerciseItem("Prone T Raise (Dumbbell)", "Upper Back", "Dumbbell"),
    ExerciseItem("Prone T Raise (Bodyweight)", "Upper Back", "Bodyweight"),
    ExerciseItem("Scapular Retraction (Cable)", "Upper Back", "Cable"),
    ExerciseItem("Scapular Retraction (Resistance Band)", "Upper Back", "Resistance Band"),
    ExerciseItem("Shrug (Barbell)", "Upper Back", "Barbell"),
    ExerciseItem("Shrug (Dumbbell)", "Upper Back", "Dumbbell"),
    ExerciseItem("Shrug (Machine)", "Upper Back", "Machine"),
    ExerciseItem("Incline Push-Up (Bodyweight)", "Chest", "Bodyweight"),
    ExerciseItem("Incline Push-Up (Weighted)", "Chest", "Weighted"),
    ExerciseItem("Decline Push-Up (Bodyweight)", "Chest", "Bodyweight"),
    ExerciseItem("Decline Push-Up (Weighted)", "Chest", "Weighted"),
    ExerciseItem("Single-Arm Cable Press (Cable)", "Chest", "Cable"),
    ExerciseItem("Standing Cable Press (Cable)", "Chest", "Cable"),
    ExerciseItem("Meadows Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Seal Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Seal Row (Dumbbell)", "Back", "Dumbbell"),
    ExerciseItem("Kneeling Single-Arm Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Neutral-Grip Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Neutral-Grip Pulldown (Machine)", "Back", "Machine"),
    ExerciseItem("Cable External Rotation (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Dumbbell External Rotation (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("21s Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("21s Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("21s Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Bayesian Hammer Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Tate Press (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("PJR Pullover (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("PJR Pullover (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Box Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Box Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Pause Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Tempo Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Tempo Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Curtsy Lunge (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Curtsy Lunge (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Lateral Step-Up (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Lateral Step-Up (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Slider Leg Curl (Slider)", "Hamstrings", "Slider"),
    ExerciseItem("Slider Leg Curl (Bodyweight)", "Hamstrings", "Bodyweight"),
    ExerciseItem("Banded Leg Curl (Resistance Band)", "Hamstrings", "Resistance Band"),
    ExerciseItem("B-Stance Hip Thrust (Barbell)", "Glutes", "Barbell"),
    ExerciseItem("B-Stance Hip Thrust (Dumbbell)", "Glutes", "Dumbbell"),
    ExerciseItem("Single-Leg Hip Thrust (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Single-Leg Hip Thrust (Barbell)", "Glutes", "Barbell"),
    ExerciseItem("Cable Hip Extension (Cable)", "Glutes", "Cable"),
    ExerciseItem("Seated Soleus Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Seated Soleus Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Dead Bug (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Dead Bug (Resistance Band)", "Abs", "Resistance Band"),
    ExerciseItem("Bird Dog (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Woodchop (Cable)", "Abs", "Cable"),
    ExerciseItem("Woodchop (Medicine Ball)", "Abs", "Medicine Ball"),
    ExerciseItem("Kneeling Cable Rotation (Cable)", "Abs", "Cable"),
    ExerciseItem("Towel Dead Hang (Bodyweight)", "Forearms", "Bodyweight"),
    ExerciseItem("Grip Crush (Hand Gripper)", "Forearms", "Hand Gripper"),
    ExerciseItem("Cossack Squat (Bodyweight)", "Adductors", "Bodyweight"),
    ExerciseItem("Cossack Squat (Dumbbell)", "Adductors", "Dumbbell"),
    ExerciseItem("Monster Walk (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("Band Pull-Apart (Resistance Band)", "Upper Back", "Resistance Band"),
    ExerciseItem("Wall Slide (Bodyweight)", "Upper Back", "Bodyweight"),
    ExerciseItem("Incline Chest Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Incline Chest Press (Plate-Loaded Machine)", "Chest", "Plate-Loaded Machine"),
    ExerciseItem("Pec Deck Fly (Machine)", "Chest", "Machine"),
    ExerciseItem("Single-Arm Chest Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Single-Arm Chest Press (Cable)", "Chest", "Cable"),
    ExerciseItem("High Row (Machine)", "Back", "Machine"),
    ExerciseItem("High Row (Plate-Loaded Machine)", "Back", "Plate-Loaded Machine"),
    ExerciseItem("Low Row (Machine)", "Back", "Machine"),
    ExerciseItem("Low Row (Cable)", "Back", "Cable"),
    ExerciseItem("Pullover (Machine)", "Back", "Machine"),
    ExerciseItem("Pullover (Cable)", "Back", "Cable"),
    ExerciseItem("Machine Lateral Raise (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Cable Rear Delt Row (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Cable Curl (Straight-Bar Cable)", "Biceps", "Straight-Bar Cable"),
    ExerciseItem("Cable Curl (Rope Cable)", "Biceps", "Rope Cable"),
    ExerciseItem("Cable Curl (Single-Arm Cable)", "Biceps", "Single-Arm Cable"),
    ExerciseItem("Cable Overhead Extension (Rope Cable)", "Triceps", "Rope Cable"),
    ExerciseItem("Cable Overhead Extension (Single-Arm Cable)", "Triceps", "Single-Arm Cable"),
    ExerciseItem("Pendulum Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Belt Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Adductor Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Prone Leg Curl (Machine)", "Hamstrings", "Machine"),
    ExerciseItem("Seated Leg Curl (Machine)", "Hamstrings", "Machine"),
    ExerciseItem("Glute Drive (Machine)", "Glutes", "Machine"),
    ExerciseItem("Abduction Kickback (Cable)", "Glutes", "Cable"),
    ExerciseItem("Calf Press (Machine)", "Calves", "Machine"),
    ExerciseItem("Abdominal Machine Crunch (Machine)", "Abs", "Machine"),
    ExerciseItem("Rotary Torso (Machine)", "Abs", "Machine"),
    ExerciseItem("Cable Wrist Flexion (Cable)", "Forearms", "Cable"),
    ExerciseItem("Cable Wrist Extension (Cable)", "Forearms", "Cable"),
    ExerciseItem("Bench Press (Close-Grip Barbell)", "Chest", "Close-Grip Barbell"),
    ExerciseItem("Bench Press (Wide-Grip Barbell)", "Chest", "Wide-Grip Barbell"),
    ExerciseItem("Bench Press (Neutral-Grip Dumbbell)", "Chest", "Neutral-Grip Dumbbell"),
    ExerciseItem("Incline Bench Press (Close-Grip Barbell)", "Chest", "Close-Grip Barbell"),
    ExerciseItem("Incline Bench Press (Neutral-Grip Dumbbell)", "Chest", "Neutral-Grip Dumbbell"),
    ExerciseItem("Lat Pulldown (Reverse-Grip Cable)", "Back", "Reverse-Grip Cable"),
    ExerciseItem("Lat Pulldown (Neutral-Grip Cable)", "Back", "Neutral-Grip Cable"),
    ExerciseItem("Seated Cable Row (Neutral-Grip Cable)", "Back", "Neutral-Grip Cable"),
    ExerciseItem("Seated Cable Row (Underhand Cable)", "Back", "Underhand Cable"),
    ExerciseItem("Deadlift (Sumo Barbell)", "Back", "Sumo Barbell"),
    ExerciseItem("Deadlift (Deficit Barbell)", "Back", "Deficit Barbell"),
    ExerciseItem("Deadlift (Block Pull Barbell)", "Back", "Block Pull Barbell"),
    ExerciseItem("Overhead Press (Seated Dumbbell)", "Shoulders", "Seated Dumbbell"),
    ExerciseItem("Overhead Press (Standing Dumbbell)", "Shoulders", "Standing Dumbbell"),
    ExerciseItem("Squat (High-Bar Barbell)", "Legs", "High-Bar Barbell"),
    ExerciseItem("Squat (Low-Bar Barbell)", "Legs", "Low-Bar Barbell"),
    ExerciseItem("Squat (Safety-Bar)", "Legs", "Safety-Bar"),
    ExerciseItem("Leg Press (Narrow-Stance Machine)", "Legs", "Narrow-Stance Machine"),
    ExerciseItem("Leg Press (Wide-Stance Machine)", "Legs", "Wide-Stance Machine"),
    ExerciseItem("Romanian Deadlift (Single-Leg Barbell)", "Hamstrings", "Single-Leg Barbell"),
    ExerciseItem("Romanian Deadlift (B-Stance Dumbbell)", "Hamstrings", "B-Stance Dumbbell"),
    ExerciseItem("Hip Thrust (Banded Barbell)", "Glutes", "Banded Barbell"),
    ExerciseItem("Hip Thrust (Single-Leg Bodyweight)", "Glutes", "Single-Leg Bodyweight"),
    ExerciseItem("Paused Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Paused Bench Press (Dumbbell)", "Chest", "Dumbbell"),
    ExerciseItem("Tempo Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Tempo Bench Press (Smith Machine)", "Chest", "Smith Machine"),
    ExerciseItem("Wide-Grip Bench Press (Barbell)", "Chest", "Barbell"),
    ExerciseItem("Wide-Grip Bench Press (Smith Machine)", "Chest", "Smith Machine"),
    ExerciseItem("Close-Grip Chest Press (Machine)", "Chest", "Machine"),
    ExerciseItem("Close-Grip Chest Press (Cable)", "Chest", "Cable"),
    ExerciseItem("Single-Arm Chest Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Single-Arm Chest Fly (Machine)", "Chest", "Machine"),
    ExerciseItem("Standing Cable Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Kneeling Cable Fly (Cable)", "Chest", "Cable"),
    ExerciseItem("Resistance Band Chest Press (Resistance Band)", "Chest", "Resistance Band"),
    ExerciseItem("Medicine Ball Chest Pass (Medicine Ball)", "Chest", "Medicine Ball"),
    ExerciseItem("Underhand Lat Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Underhand Lat Pulldown (Machine)", "Back", "Machine"),
    ExerciseItem("Wide-Grip Lat Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Wide-Grip Lat Pulldown (Machine)", "Back", "Machine"),
    ExerciseItem("Close-Grip Lat Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Close-Grip Lat Pulldown (Machine)", "Back", "Machine"),
    ExerciseItem("Paused Barbell Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Underhand Barbell Row (Barbell)", "Back", "Barbell"),
    ExerciseItem("Wide-Grip Seated Row (Cable)", "Back", "Cable"),
    ExerciseItem("Wide-Grip Seated Row (Machine)", "Back", "Machine"),
    ExerciseItem("Neutral-Grip Seated Row (Cable)", "Back", "Cable"),
    ExerciseItem("Neutral-Grip Seated Row (Machine)", "Back", "Machine"),
    ExerciseItem("Single-Arm Lat Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Kneeling Straight-Arm Pulldown (Cable)", "Back", "Cable"),
    ExerciseItem("Seated Overhead Press (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Seated Overhead Press (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Seated Overhead Press (Machine)", "Shoulders", "Machine"),
    ExerciseItem("Push Press (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Push Press (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Behind-the-Neck Press (Barbell)", "Shoulders", "Barbell"),
    ExerciseItem("Behind-the-Neck Press (Smith Machine)", "Shoulders", "Smith Machine"),
    ExerciseItem("Leaning Lateral Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Leaning Lateral Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Partial Lateral Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Partial Lateral Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Bent-Over Rear Delt Raise (Dumbbell)", "Shoulders", "Dumbbell"),
    ExerciseItem("Bent-Over Rear Delt Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Cable Front Raise (Cable)", "Shoulders", "Cable"),
    ExerciseItem("Plate Front Raise (Weight Plate)", "Shoulders", "Weight Plate"),
    ExerciseItem("Alternating Dumbbell Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Seated Dumbbell Curl (Dumbbell)", "Biceps", "Dumbbell"),
    ExerciseItem("Standing EZ-Bar Curl (EZ Bar)", "Biceps", "EZ Bar"),
    ExerciseItem("Wide-Grip Barbell Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("Close-Grip Barbell Curl (Barbell)", "Biceps", "Barbell"),
    ExerciseItem("Cable Preacher Curl (Cable)", "Biceps", "Cable"),
    ExerciseItem("Machine Preacher Curl (Machine)", "Biceps", "Machine"),
    ExerciseItem("Rope Hammer Curl (Rope Cable)", "Biceps", "Rope Cable"),
    ExerciseItem("Close-Grip Push-Up (Bodyweight)", "Triceps", "Bodyweight"),
    ExerciseItem("Close-Grip Push-Up (Weighted)", "Triceps", "Weighted"),
    ExerciseItem("Reverse-Grip Pushdown (Cable)", "Triceps", "Cable"),
    ExerciseItem("Rope Pushdown (Rope Cable)", "Triceps", "Rope Cable"),
    ExerciseItem("V-Bar Pushdown (V-Bar Cable)", "Triceps", "V-Bar Cable"),
    ExerciseItem("Single-Arm Overhead Extension (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Single-Arm Overhead Extension (Cable)", "Triceps", "Cable"),
    ExerciseItem("Seated Overhead Extension (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Seated Overhead Extension (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("Incline Skull Crusher (EZ Bar)", "Triceps", "EZ Bar"),
    ExerciseItem("Incline Skull Crusher (Dumbbell)", "Triceps", "Dumbbell"),
    ExerciseItem("Heel-Elevated Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Heel-Elevated Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Narrow-Stance Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Narrow-Stance Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Wide-Stance Squat (Barbell)", "Legs", "Barbell"),
    ExerciseItem("Wide-Stance Squat (Smith Machine)", "Legs", "Smith Machine"),
    ExerciseItem("Box Goblet Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Box Goblet Squat (Kettlebell)", "Legs", "Kettlebell"),
    ExerciseItem("Reverse Hack Squat (Machine)", "Legs", "Machine"),
    ExerciseItem("Single-Leg Press (Machine)", "Legs", "Machine"),
    ExerciseItem("Lateral Lunge (Kettlebell)", "Legs", "Kettlebell"),
    ExerciseItem("Deficit Reverse Lunge (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Front-Foot Elevated Split Squat (Dumbbell)", "Legs", "Dumbbell"),
    ExerciseItem("Front-Foot Elevated Split Squat (Bodyweight)", "Legs", "Bodyweight"),
    ExerciseItem("Single-Leg Seated Leg Curl (Machine)", "Hamstrings", "Machine"),
    ExerciseItem("Single-Leg Lying Leg Curl (Machine)", "Hamstrings", "Machine"),
    ExerciseItem("Standing Single-Leg Curl (Machine)", "Hamstrings", "Machine"),
    ExerciseItem("Banded Good Morning (Resistance Band)", "Hamstrings", "Resistance Band"),
    ExerciseItem("Deficit Romanian Deadlift (Barbell)", "Hamstrings", "Barbell"),
    ExerciseItem("Deficit Romanian Deadlift (Dumbbell)", "Hamstrings", "Dumbbell"),
    ExerciseItem("Paused Romanian Deadlift (Barbell)", "Hamstrings", "Barbell"),
    ExerciseItem("Cable Romanian Deadlift (Cable)", "Hamstrings", "Cable"),
    ExerciseItem("Banded Glute Bridge (Resistance Band)", "Glutes", "Resistance Band"),
    ExerciseItem("Paused Hip Thrust (Barbell)", "Glutes", "Barbell"),
    ExerciseItem("Paused Hip Thrust (Smith Machine)", "Glutes", "Smith Machine"),
    ExerciseItem("Single-Leg Glute Bridge (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Single-Leg Glute Bridge (Dumbbell)", "Glutes", "Dumbbell"),
    ExerciseItem("Cable Glute Kickback (Cable)", "Glutes", "Cable"),
    ExerciseItem("Quadruped Hip Extension (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Quadruped Hip Extension (Resistance Band)", "Glutes", "Resistance Band"),
    ExerciseItem("Bench-Supported Hip Extension (Bodyweight)", "Glutes", "Bodyweight"),
    ExerciseItem("Bench-Supported Hip Extension (Weighted)", "Glutes", "Weighted"),
    ExerciseItem("Donkey Calf Raise (Bodyweight)", "Calves", "Bodyweight"),
    ExerciseItem("Bent-Knee Calf Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Bent-Knee Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Single-Leg Seated Calf Raise (Dumbbell)", "Calves", "Dumbbell"),
    ExerciseItem("Single-Leg Seated Calf Raise (Machine)", "Calves", "Machine"),
    ExerciseItem("Toe Press (Machine)", "Calves", "Machine"),
    ExerciseItem("Weighted Crunch (Weight Plate)", "Abs", "Weight Plate"),
    ExerciseItem("Weighted Crunch (Dumbbell)", "Abs", "Dumbbell"),
    ExerciseItem("Decline Reverse Crunch (Bench)", "Abs", "Bench"),
    ExerciseItem("Hollow Body Hold (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Cable Side Bend (Cable)", "Abs", "Cable"),
    ExerciseItem("Weighted Sit-Up (Weight Plate)", "Abs", "Weight Plate"),
    ExerciseItem("Weighted Sit-Up (Medicine Ball)", "Abs", "Medicine Ball"),
    ExerciseItem("Stability Ball Crunch (Stability Ball)", "Abs", "Stability Ball"),
    ExerciseItem("Stability Ball Rollout (Stability Ball)", "Abs", "Stability Ball"),
    ExerciseItem("Plank Shoulder Tap (Bodyweight)", "Abs", "Bodyweight"),
    ExerciseItem("Behind-the-Back Wrist Curl (Barbell)", "Forearms", "Barbell"),
    ExerciseItem("Seated Reverse Wrist Curl (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Barbell Finger Curl (Barbell)", "Forearms", "Barbell"),
    ExerciseItem("Dumbbell Finger Curl (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Suitcase Carry (Dumbbell)", "Forearms", "Dumbbell"),
    ExerciseItem("Suitcase Carry (Kettlebell)", "Forearms", "Kettlebell"),
    ExerciseItem("Lying Hip Adduction (Bodyweight)", "Adductors", "Bodyweight"),
    ExerciseItem("Lying Hip Adduction (Ankle Weight)", "Adductors", "Ankle Weight"),
    ExerciseItem("Standing Band Adduction (Resistance Band)", "Adductors", "Resistance Band"),
    ExerciseItem("Cable Standing Adduction (Cable)", "Adductors", "Cable"),
    ExerciseItem("Side-Lying Hip Abduction (Bodyweight)", "Abductors", "Bodyweight"),
    ExerciseItem("Side-Lying Hip Abduction (Ankle Weight)", "Abductors", "Ankle Weight"),
    ExerciseItem("Quadruped Hip Abduction (Bodyweight)", "Abductors", "Bodyweight"),
    ExerciseItem("Quadruped Hip Abduction (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("Standing Band Hip Abduction (Resistance Band)", "Abductors", "Resistance Band"),
    ExerciseItem("High Cable Row (Cable)", "Upper Back", "Cable"),
    ExerciseItem("Wide-Grip Face Pull (Cable)", "Upper Back", "Cable"),
    ExerciseItem("Band Face Pull (Resistance Band)", "Upper Back", "Resistance Band"),
    ExerciseItem("Incline Bench Rear Delt Row (Dumbbell)", "Upper Back", "Dumbbell"),
    ExerciseItem("Prone Reverse Fly (Dumbbell)", "Upper Back", "Dumbbell")
)

@Composable
fun ExerciseListScreen(
    muscleName: String = "All Muscles",
    onCancel: () -> Unit,
    onCreate: (List<ExerciseItem>) -> Unit
) {
    var searchText by remember { mutableStateOf("") }

    var selectedExercises by remember {
        mutableStateOf(setOf<ExerciseItem>())
    }

    var equipmentFilter by remember {
        mutableStateOf("All Equipment")
    }

    var muscleFilter by remember(muscleName) {
        mutableStateOf(
            when (muscleName) {
                "Chest + Triceps" -> "Chest + Triceps"
                "Back + Biceps" -> "Back + Biceps"
                "Shoulders + Legs" -> "Shoulders + Legs"
                else -> "All Muscles"
            }
        )
    }

    var showEquipmentMenu by remember { mutableStateOf(false) }
    var showMuscleMenu by remember { mutableStateOf(false) }
    var infoExercise by remember { mutableStateOf<ExerciseItem?>(null) }

    val query = searchText.trim()

    val filteredExercises = remember(query, equipmentFilter, muscleFilter) {
        exerciseList.filter { exercise ->
            val matchesSearch = query.isBlank() ||
                    exercise.name.contains(query, ignoreCase = true) ||
                    exercise.muscle.contains(query, ignoreCase = true) ||
                    exercise.equipment.contains(query, ignoreCase = true)

            val matchesEquipment =
                equipmentFilter == "All Equipment" ||
                        exercise.equipment.equals(equipmentFilter, ignoreCase = true)

            val matchesMuscle = when (muscleFilter) {
                "All Muscles" -> true
                "Chest + Triceps" ->
                    exercise.muscle == "Chest" || exercise.muscle == "Triceps"
                "Back + Biceps" ->
                    exercise.muscle == "Back" ||
                            exercise.muscle == "Upper Back" ||
                            exercise.muscle == "Biceps"
                "Shoulders + Legs" ->
                    exercise.muscle == "Shoulders" ||
                            exercise.muscle == "Legs" ||
                            exercise.muscle == "Hamstrings" ||
                            exercise.muscle == "Glutes" ||
                            exercise.muscle == "Calves"
                else -> exercise.muscle.equals(muscleFilter, ignoreCase = true)
            }

            matchesSearch && matchesEquipment && matchesMuscle
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(DarkGray)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Cancel",
                color = Blue,
                fontSize = 16.sp,
                modifier = Modifier.clickable { onCancel() }
            )

            Text(
                text = "Add Exercise",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Create",
                color = if (selectedExercises.isNotEmpty()) Blue else Color.Gray,
                fontSize = 16.sp,
                modifier = Modifier.clickable {
                    if (selectedExercises.isNotEmpty()) {
                        onCreate(selectedExercises.toList())
                    }
                }
            )
        }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search 500+ exercises", color = Color.Gray)
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.Gray
                    )
                },
                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        TextButton(onClick = { searchText = "" }) {
                            Text("Clear", color = Blue)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = DarkGray,
                    unfocusedContainerColor = DarkGray,
                    focusedBorderColor = Blue,
                    unfocusedBorderColor = DarkGray,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Blue
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    Button(
                        onClick = { showEquipmentMenu = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkGray
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            equipmentFilter,
                            color = Color.White,
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }

                    DropdownMenu(
                        expanded = showEquipmentMenu,
                        onDismissRequest = { showEquipmentMenu = false }
                    ) {
                        listOf(
                            "All Equipment",
                            "Ab Wheel",
                            "Assisted",
                            "Assisted Machine",
                            "B-Stance Dumbbell",
                            "Banded Barbell",
                            "Barbell",
                            "Bench",
                            "Block Pull Barbell",
                            "Bodyweight",
                            "Cable",
                            "Cable High-to-Low",
                            "Cable Low-to-High",
                            "Cable Mid",
                            "Captain's Chair",
                            "Chest-Supported Machine",
                            "Close-Grip Barbell",
                            "Close-Grip Cable",
                            "Deficit Barbell",
                            "Dumbbell",
                            "EZ Bar",
                            "Hand Gripper",
                            "High-Bar Barbell",
                            "Kettlebell",
                            "Low-Bar Barbell",
                            "Lying Machine",
                            "Machine",
                            "Medicine Ball",
                            "Narrow-Stance Machine",
                            "Neutral-Grip Cable",
                            "Neutral-Grip Dumbbell",
                            "Plate",
                            "Plate-Loaded Machine",
                            "Resistance Band",
                            "Reverse-Grip Cable",
                            "Rope Cable",
                            "Safety-Bar",
                            "Seated Dumbbell",
                            "Seated Machine",
                            "Single-Arm Cable",
                            "Single-Arm Machine",
                            "Single-Leg Barbell",
                            "Single-Leg Bodyweight",
                            "Single-Leg Machine",
                            "Smith Machine",
                            "Standing Dumbbell",
                            "Standing Machine",
                            "Straight-Bar Cable",
                            "Sumo Barbell",
                            "Trap Bar",
                            "Underhand Cable",
                            "Weight Plate",
                            "Weighted",
                            "Wide-Grip Barbell",
                            "Wide-Grip Cable",
                            "Wide-Stance Machine",
                            "Wrist Roller",
                            "Slider"
                        ).forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    equipmentFilter = item
                                    showEquipmentMenu = false
                                }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    Button(
                        onClick = { showMuscleMenu = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkGray
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            muscleFilter,
                            color = Color.White,
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }

                    DropdownMenu(
                        expanded = showMuscleMenu,
                        onDismissRequest = { showMuscleMenu = false }
                    ) {
                        listOf(
                            "All Muscles",
                            "Chest",
                            "Upper Back",
                            "Back",
                            "Shoulders",
                            "Biceps",
                            "Triceps",
                            "Forearms",
                            "Abs",
                            "Glutes",
                            "Legs",
                            "Hamstrings",
                            "Calves",
                            "Adductors",
                            "Abductors",
                            "Chest + Triceps",
                            "Back + Biceps",
                            "Shoulders + Legs"
                        ).forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    muscleFilter = item
                                    showMuscleMenu = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Exercises",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${filteredExercises.size} found",
                    color = Color.Gray,
                    fontSize = 13.sp
                )
            }

            if (filteredExercises.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No exercises found. Try another search.",
                        color = Color.Gray
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(
                        top = 6.dp,
                        bottom = 16.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    items(
                        items = filteredExercises,
                        key = { exercise ->
                            "${exercise.name}-${exercise.muscle}-${exercise.equipment}"
                        }
                    ) { exercise ->
                        val isSelected = selectedExercises.contains(exercise)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    if (isSelected) Color(0xFF002039)
                                    else Color.Black,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    selectedExercises =
                                        if (isSelected) selectedExercises - exercise
                                        else selectedExercises + exercise
                                }
                                .padding(horizontal = 12.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(58.dp)
                                    .background(Color.White, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.FitnessCenter,
                                    contentDescription = null,
                                    tint = Color.DarkGray,
                                    modifier = Modifier.size(29.dp)
                                )
                                if (isSelected) {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = "Selected",
                                        tint = Blue,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .size(21.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(13.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = exercise.name,
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${exercise.muscle} • ${exercise.equipment}",
                                    color = Color.Gray,
                                    fontSize = 13.sp
                                )
                            }

                            IconButton(onClick = { infoExercise = exercise }) {
                                Icon(
                                    Icons.Default.Info,
                                    contentDescription = "Exercise information",
                                    tint = Color.Gray
                                )
                            }
                        }

                        HorizontalDivider(color = Color(0xFF252525))
                    }
                }
            }

            if (selectedExercises.isNotEmpty()) {
                Button(
                    onClick = { onCreate(selectedExercises.toList()) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 12.dp)
                        .height(54.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue
                    )
                ) {
                    Text(
                        text = "Add ${selectedExercises.size} exercise" +
                                if (selectedExercises.size > 1) "s" else "",
                        fontSize = 17.sp,
                        color = Color.White
                    )
                }
            }
        }
    }

    infoExercise?.let { exercise ->
        AlertDialog(
            onDismissRequest = { infoExercise = null },
            title = { Text(exercise.name) },
            text = {
                Text(
                    "Muscle: ${exercise.muscle}\n" +
                            "Equipment: ${exercise.equipment}"
                )
            },
            confirmButton = {
                TextButton(onClick = { infoExercise = null }) {
                    Text("Close")
                }
            }
        )
    }
}
