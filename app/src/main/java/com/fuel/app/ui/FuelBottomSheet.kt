package com.fuel.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fuel.app.data.*
import com.fuel.app.ui.theme.FuelColors as F

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FuelBottomSheet(panel: Panel, state: DiaryState, meal: MealTime, onDismiss: () -> Unit, onFood: (Food) -> Unit, onDone: (String) -> Unit) {
    ModalBottomSheet(onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true), containerColor = F.Surface) {
        Column(Modifier.fillMaxWidth().imePadding().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp).padding(bottom = 26.dp)) {
            Text(when (panel) {
                Panel.Search -> "Find your food"
                Panel.AddFood -> "Add to ${meal.title.lowercase()}"
                Panel.Scan -> "Scan your food"
                Panel.Voice -> "Say it. Log it."
                Panel.Notifications -> "A little nudge"
                Panel.MacroDetails -> "Your macro balance"
                Panel.Goals -> "Your daily goals"
                Panel.About -> "A little more about Fuel"
            }, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(9.dp))
            when (panel) {
                Panel.Search, Panel.AddFood -> FoodPicker(onFood)
                Panel.Scan -> ScanPreview(onFood)
                Panel.Voice -> VoicePreview(onFood)
                Panel.Goals -> GoalEditor(state, onDone)
                Panel.Notifications -> {
                    Text("Small reminders for better days.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
                    Spacer(Modifier.height(18.dp))
                    SettingsRow(Icons.Outlined.WaterDrop, "Time for a water break?", "You've logged ${state.waterMl} ml today.") { state.addWater(); onDone("300 ml of water added") }
                    SettingsRow(Icons.Outlined.Restaurant, "Something good for your next meal", "Your next good choice is waiting.") { onFood(foodById("chicken")) }
                    SettingsRow(Icons.Outlined.FavoriteBorder, "Keep your favorites close", "Save the meals you come back to.") { onFood(foodById("oats")) }
                }
                Panel.MacroDetails -> {
                    Text("A little of everything. A better balance.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
                    Spacer(Modifier.height(25.dp))
                    MacroDetail("Protein", state.protein(), 140, F.Protein)
                    MacroDetail("Carbs", state.carbs(), 220, F.Carbs)
                    MacroDetail("Fat", state.fat(), 73, F.Fat)
                    MacroDetail("Fibre", state.fibre(), 30, F.Fibre)
                }
                Panel.About -> {
                    Spacer(Modifier.height(14.dp))
                    LeafAccent(Modifier.size(43.dp))
                    Spacer(Modifier.height(15.dp))
                    Text("Good food. Good energy.", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(10.dp))
                    Text("Fuel is an interactive nutrition UI demo. Explore meals, adjust servings, log water, and make it your own. All foods, nutrition values, health scores, verification labels, goals, and history are illustrative.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
                    Spacer(Modifier.height(22.dp))
                    Text("Version 1.0 · Made with Jetpack Compose", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                }
            }
        }
    }
}

@Composable
private fun FoodPicker(onFood: (Food) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    Text("Find something good, then make it yours.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
    Spacer(Modifier.height(20.dp))
    OutlinedTextField(query, { query = it }, modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium, leadingIcon = { Icon(Icons.Outlined.Search, null) }, placeholder = { Text("Search foods or meals") }, singleLine = true)
    Spacer(Modifier.height(14.dp))
    val matches = foods.filter { it.name.contains(query, true) }
    if (matches.isEmpty()) {
        Column(Modifier.fillMaxWidth().padding(vertical = 28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Outlined.SearchOff, null, Modifier.size(33.dp), tint = F.Muted)
            Spacer(Modifier.height(12.dp))
            Text("No foods found", style = MaterialTheme.typography.titleMedium)
            Text("Try oats, yogurt, chicken, or almonds.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
        }
    } else matches.forEach { food -> FoodChoiceRow(food) { onFood(food) } }
}

@Composable
private fun ScanPreview(onFood: (Food) -> Unit) {
    Text("Explore a sample food scan.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
    Spacer(Modifier.height(20.dp))
    Box(Modifier.fillMaxWidth().height(210.dp).clip(MaterialTheme.shapes.large), contentAlignment = Alignment.Center) {
        FoodPhoto(foodById("chicken"), Modifier.fillMaxSize())
        Surface(modifier = Modifier.size(138.dp), shape = MaterialTheme.shapes.large, color = androidx.compose.ui.graphics.Color.Transparent, border = BorderStroke(2.dp, F.Green)) {}
        Box(Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp).background(F.Background.copy(alpha = .8f), CircleShape).padding(horizontal = 13.dp, vertical = 5.dp)) {
            Text("Ready when you are", style = MaterialTheme.typography.labelMedium, color = F.Green)
        }
    }
    Spacer(Modifier.height(21.dp))
    GreenButton("Try demo scan", { onFood(foodById("chicken")) }, icon = Icons.Filled.CameraAlt)
}

@Composable
private fun VoicePreview(onFood: (Food) -> Unit) {
    var recognized by rememberSaveable { mutableStateOf(false) }
    Text("Give a sample voice log a try.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
    Spacer(Modifier.height(25.dp))
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { ColoredIcon(Icons.Outlined.Mic, F.Fat, size = 84.dp) }
    Spacer(Modifier.height(22.dp))
    if (recognized) {
        Text("“Grilled chicken power bowl”", style = MaterialTheme.typography.titleMedium, textAlign = androidx.compose.ui.text.style.TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        FoodChoiceRow(foodById("chicken")) { onFood(foodById("chicken")) }
    } else GreenButton("Try a sample voice log", { recognized = true })
}

@Composable
private fun GoalEditor(state: DiaryState, onDone: (String) -> Unit) {
    var calories by rememberSaveable { mutableStateOf(state.calorieGoal.toString()) }
    val value = calories.toIntOrNull()
    Text("Set a target that feels right for your day.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
    Spacer(Modifier.height(24.dp))
    OutlinedTextField(calories, { if (it.length <= 5 && it.all(Char::isDigit)) calories = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Daily calorie goal") }, suffix = { Text("kcal") }, singleLine = true, shape = MaterialTheme.shapes.medium, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
    Spacer(Modifier.height(18.dp))
    Text("Protein 140 g · Carbs 220 g · Fat 73 g\nWater 2.4 L", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
    Spacer(Modifier.height(23.dp))
    Button(onClick = { if (value != null && value > 0) { state.calorieGoal = value; onDone("Daily goal updated") } }, modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp), shape = CircleShape, enabled = value != null && value > 0) {
        Text("Save goal", style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
private fun MacroDetail(label: String, value: Int, goal: Int, color: androidx.compose.ui.graphics.Color) {
    Column(Modifier.padding(bottom = 24.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.titleMedium)
            Text("$value / $goal g", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
        }
        Spacer(Modifier.height(9.dp))
        MacroBar(value.toFloat() / goal, color)
    }
}
