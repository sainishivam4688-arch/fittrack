package com.example.fittrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class FoodItem(
    val name: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fats: Double
)



private data class NutritionTargets(
    val minWeight: Double,
    val maxWeight: Double,
    val calories: String,
    val protein: String,
    val water: String,
    val fats: String
)



private val nutritionTable = listOf(

    NutritionTargets(
        40.0, 49.9,
        "1800–2000 kcal",
        "80–100 g",
        "2.0–2.5 L",
        "45–55 g"
    ),

    NutritionTargets(
        50.0, 59.9,
        "2000–2200 kcal",
        "100–120 g",
        "2.5–3.0 L",
        "55–65 g"
    ),

    NutritionTargets(
        60.0, 69.9,
        "2200–2400 kcal",
        "120–140 g",
        "3.0–3.5 L",
        "60–70 g"
    ),

    NutritionTargets(
        70.0, 79.9,
        "2400–2600 kcal",
        "140–160 g",
        "3.0–3.5 L",
        "65–75 g"
    ),

    NutritionTargets(
        80.0, 89.9,
        "2600–2800 kcal",
        "160–180 g",
        "3.5–4.0 L",
        "70–80 g"
    ),

    NutritionTargets(
        90.0, 99.9,
        "2800–3000 kcal",
        "180–200 g",
        "3.5–4.5 L",
        "75–85 g"
    ),

    NutritionTargets(
        100.0, 120.0,
        "3000–3200 kcal",
        "200–220 g",
        "4.0–4.5 L",
        "80–90 g"
    )
)

@Composable
fun DietScreen() {

    val background = Color(0xFF101010)
    val cardColor = Color(0xFF1E1E1E)
    val blue = Color(0xFF448AFF)
    val white = Color.White
    val gray = Color.LightGray

    var bodyWeight by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFood by remember { mutableStateOf<FoodItem?>(null) }
    var quantity by remember { mutableStateOf("100") }



    val foods = remember {
        listOf(
            FoodItem("Boiled Egg", 155.0, 13.0, 1.1, 11.0),
            FoodItem("Chicken Breast", 165.0, 31.0, 0.0, 3.6),
            FoodItem("Paneer", 265.0, 18.3, 1.2, 20.8),
            FoodItem("Milk", 61.0, 3.2, 4.8, 3.3),
            FoodItem("Curd", 98.0, 11.0, 3.4, 4.3),
            FoodItem("Cooked Rice", 130.0, 2.7, 28.0, 0.3),
            FoodItem("Roti", 297.0, 9.0, 46.0, 7.0),
            FoodItem("Dal", 116.0, 9.0, 20.0, 0.4),
            FoodItem("Rajma", 127.0, 8.7, 22.8, 0.5),
            FoodItem("Chole", 164.0, 8.9, 27.4, 2.6),
            FoodItem("Boiled Potato", 87.0, 1.9, 20.1, 0.1),
            FoodItem("Sweet Potato", 86.0, 1.6, 20.1, 0.1),
            FoodItem("Banana", 89.0, 1.1, 22.8, 0.3),
            FoodItem("Apple", 52.0, 0.3, 13.8, 0.2),
            FoodItem("Orange", 47.0, 0.9, 11.8, 0.1),
            FoodItem("Mango", 60.0, 0.8, 15.0, 0.4),
            FoodItem("Papaya", 43.0, 0.5, 10.8, 0.3),
            FoodItem("Almonds", 579.0, 21.2, 21.6, 49.9),
            FoodItem("Peanuts", 567.0, 25.8, 16.1, 49.2),
            FoodItem("Walnuts", 654.0, 15.2, 13.7, 65.2),
            FoodItem("Oats", 389.0, 16.9, 66.3, 6.9),
            FoodItem("Poha", 130.0, 2.5, 27.0, 1.0),
            FoodItem("Upma", 150.0, 4.0, 25.0, 4.0),
            FoodItem("Idli", 146.0, 4.5, 29.0, 0.7),
            FoodItem("Dosa", 168.0, 4.0, 29.0, 3.7),
            FoodItem("Sambar", 60.0, 3.0, 9.0, 1.5),
            FoodItem("Sprouts", 30.0, 3.0, 6.0, 0.2),
            FoodItem("Tofu", 76.0, 8.0, 1.9, 4.8),
            FoodItem("Fish", 128.0, 26.0, 0.0, 2.7),
            FoodItem("Soybeans", 173.0, 16.6, 9.9, 9.0),
            FoodItem("Broccoli", 34.0, 2.8, 6.6, 0.4),
            FoodItem("Spinach", 23.0, 2.9, 3.6, 0.4),
            FoodItem("Carrot", 41.0, 0.9, 9.6, 0.2),
            FoodItem("Cucumber", 15.0, 0.7, 3.6, 0.1),
            FoodItem("Tomato", 18.0, 0.9, 3.9, 0.2),
            FoodItem("Ghee", 900.0, 0.0, 0.0, 100.0),
            FoodItem("Peanut Butter", 588.0, 25.0, 20.0, 50.0),
            FoodItem("Lassi", 60.0, 3.0, 7.0, 2.0),
            FoodItem("Khichdi", 120.0, 4.0, 20.0, 3.0),
            FoodItem("Besan Chilla", 190.0, 10.0, 22.0, 7.0),
            FoodItem("Aloo Paratha", 260.0, 5.0, 36.0, 11.0),
            FoodItem("Samosa", 262.0, 4.0, 32.0, 13.0),
            FoodItem("Dhokla", 160.0, 7.0, 25.0, 4.0),
            FoodItem("Ragi", 336.0, 7.3, 72.0, 1.5),
            FoodItem("Quinoa", 120.0, 4.4, 21.3, 1.9),
            FoodItem("Dates", 282.0, 2.5, 75.0, 0.4),
            FoodItem("Raisins", 299.0, 3.1, 79.0, 0.5)
        )
    }

    val weight = bodyWeight.toDoubleOrNull()

    val validWeight =
        weight != null && weight > 0 && weight <= 500



    val selectedTargets = weight?.let { enteredWeight ->
        nutritionTable.firstOrNull {
            enteredWeight >= it.minWeight &&
                    enteredWeight <= it.maxWeight
        }
    }



    val filteredFoods = foods.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    val quantityValue =
        quantity.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Diet & Nutrition",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = white
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Enter Your Body Weight",
            color = white,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = bodyWeight,
            onValueChange = { bodyWeight = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter weight in kg", color = gray)
            },
            suffix = {
                Text("kg", color = white)
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = white,
                unfocusedTextColor = white,
                focusedBorderColor = blue,
                unfocusedBorderColor = Color.Gray,
                cursorColor = blue
            )
        )

        if (bodyWeight.isNotBlank() && !validWeight) {
            Text(
                text = "Please enter a valid weight.",
                color = Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))



        if (validWeight) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Your Nutrition Information",
                        color = white,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Body Weight: $bodyWeight kg",
                        color = blue,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (selectedTargets != null) {

                        Text(
                            text = "Weight Range: ${selectedTargets.minWeight} - ${selectedTargets.maxWeight} kg",
                            color = blue,
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        NutritionResult(
                            "Daily Calories",
                            selectedTargets.calories
                        )

                        NutritionResult(
                            "Protein",
                            selectedTargets.protein
                        )

                        NutritionResult(
                            "Water",
                            selectedTargets.water
                        )

                        NutritionResult(
                            "Healthy Fats",
                            selectedTargets.fats
                        )

                    } else {

                        Text(
                            text = "No nutrition range available for this weight.",
                            color = gray,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))



        Text(
            text = "Search Indian Food",
            color = white,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                searchQuery = it
                selectedFood = null
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Search food...", color = gray)
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = white,
                unfocusedTextColor = white,
                focusedBorderColor = blue,
                unfocusedBorderColor = Color.Gray,
                cursorColor = blue
            )
        )

        Spacer(modifier = Modifier.height(12.dp))



        filteredFoods.forEach { item ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                ),
                onClick = {
                    selectedFood = item
                    quantity = "100"
                }
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = item.name,
                        color = white,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "${item.calories.toInt()} kcal / 100g",
                        color = blue,
                        fontSize = 13.sp
                    )
                }
            }
        }

        if (filteredFoods.isEmpty() && searchQuery.isNotBlank()) {
            Text(
                text = "Food not found.",
                color = gray,
                modifier = Modifier.padding(12.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))



        selectedFood?.let { food ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = food.name,
                        color = white,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Enter Food Quantity",
                        color = gray,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = quantity,
                        onValueChange = { quantity = it },
                        modifier = Modifier.fillMaxWidth(),
                        suffix = {
                            Text("grams", color = white)
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = white,
                            unfocusedTextColor = white,
                            focusedBorderColor = blue,
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    val multiplier = quantityValue / 100.0

                    Text(
                        text = "Nutrition for ${quantityValue.formatValue()} grams",
                        color = blue,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    NutritionResult(
                        "Calories",
                        "${(food.calories * multiplier).formatValue()} kcal"
                    )

                    NutritionResult(
                        "Protein",
                        "${(food.protein * multiplier).formatValue()} g"
                    )

                    NutritionResult(
                        "Fats",
                        "${(food.fats * multiplier).formatValue()} g"
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Food values are approximate and may vary with ingredients and cooking methods.",
                        color = gray,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}



@Composable
private fun NutritionResult(
    title: String,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            color = Color.LightGray,
            fontSize = 15.sp
        )

        Text(
            text = value,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}



private fun Double.formatValue(): String {
    return String.format("%.1f", this)
}