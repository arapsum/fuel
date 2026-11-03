package com.fuel.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.fuel.app.data.*
import com.fuel.app.ui.theme.FuelColors as F
import com.fuel.app.ui.theme.FuelTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MealsScreen(state: DiaryState, day: Int, onDay: (Int) -> Unit, onFood: (Food, MealTime) -> Unit, onAdd: (MealTime) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp).padding(top = 16.dp, bottom = 15.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(when (day) { -1 -> "Yesterday’s meals"; 1 -> "Tomorrow’s meals"; else -> "Today’s meals" }, style = MaterialTheme.typography.headlineLarge)
                Text("Good food. Good energy.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
            }
            Button({ onAdd(MealTime.Lunch) }, contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp), shape = CircleShape) {
                Icon(Icons.Outlined.Add, null, Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text("Add", style = MaterialTheme.typography.labelLarge)
            }
        }
        Spacer(Modifier.height(19.dp))
        Row(Modifier.fillMaxWidth().background(F.Raised, CircleShape)) {
            listOf(-1 to "Yesterday", 0 to "Today", 1 to "Tomorrow").forEach { (offset, label) ->
                TextButton(
                    onClick = { onDay(offset) },
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).semantics { selected = day == offset; role = Role.Tab },
                    shape = CircleShape,
                    colors = ButtonDefaults.textButtonColors(containerColor = if (day == offset) F.GreenDim else androidx.compose.ui.graphics.Color.Transparent, contentColor = if (day == offset) F.Green else F.Muted),
                ) { Text(label, style = MaterialTheme.typography.labelMedium) }
            }
        }
        Spacer(Modifier.height(23.dp))
        MealTime.entries.forEach { meal ->
            val entries = state.entries(day, meal)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    when (meal) { MealTime.Dinner -> Icons.Outlined.DarkMode; MealTime.Lunch -> Icons.Filled.WbSunny; else -> Icons.Outlined.WbSunny },
                    null, Modifier.size(27.dp), tint = if (meal == MealTime.Dinner) F.Muted else F.Carbs,
                )
                Spacer(Modifier.width(12.dp))
                Text(meal.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Text("${entries.sumOf { it.food.calories * it.quantity }} kcal", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
            }
            Spacer(Modifier.height(11.dp))
            if (entries.isEmpty()) EmptyMeal(meal) { onAdd(meal) }
            else entries.forEachIndexed { index, entry ->
                if (index > 0) Spacer(Modifier.height(8.dp))
                MealFoodCard(entry, { onFood(entry.food, meal) }, { state.changeQuantity(entry.food, meal, -1, day) }, { state.changeQuantity(entry.food, meal, 1, day) })
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun MealFoodCard(entry: LoggedFood, onClick: () -> Unit, onMinus: () -> Unit, onPlus: () -> Unit) {
    val food = entry.food
    FuelCard(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(start = 11.dp, top = 10.dp, bottom = 10.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            FoodPhoto(food, Modifier.size(65.dp, 76.dp).clip(MaterialTheme.shapes.small).clickable(onClick = onClick))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small).clickable(onClick = onClick).padding(end = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(food.name, style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(3.dp))
                        Text(food.portion, style = MaterialTheme.typography.bodySmall, color = F.Muted)
                    }
                    Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, "View ${food.name} for ${entry.meal.title}", Modifier.size(19.dp), tint = F.Faint)
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("${food.protein * entry.quantity}P", style = MaterialTheme.typography.labelSmall, color = F.Protein)
                        Text("${food.carbs * entry.quantity}C", style = MaterialTheme.typography.labelSmall, color = F.Carbs)
                        Text("${food.fat * entry.quantity}F", style = MaterialTheme.typography.labelSmall, color = F.Fat)
                        Text("${food.fibre * entry.quantity}f", style = MaterialTheme.typography.labelSmall, color = F.Fibre)
                    }
                    QuantityControl(entry.quantity, onMinus, onPlus, food.name)
                }
            }
        }
    }
}

@Composable
private fun EmptyMeal(meal: MealTime, onClick: () -> Unit) {
    FuelCard(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.large).clickable(onClick = onClick)) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
            ColoredIcon(Icons.Outlined.Add, F.Muted, size = 45.dp)
            Spacer(Modifier.width(16.dp))
            Column {
                Text("Nothing logged yet", style = MaterialTheme.typography.titleSmall)
                Text("Tap + to add your ${meal.title.lowercase()}.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
            }
        }
    }
}

@Preview(name = "02 · Meals", widthDp = 411, heightDp = 891, showSystemUi = true)
@Composable
private fun MealsPreview() { FuelTheme { PreviewShell(Destination.Meals) { MealsScreen(DiaryState(), 0, {}, { _, _ -> }, {}) } } }
