package com.fuel.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.fuel.app.data.*
import com.fuel.app.ui.theme.FuelColors as F

@Composable
fun ProgressScreen(state: DiaryState, onGoals: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Your progress", style = MaterialTheme.typography.headlineLarge)
        Text("One good choice at a time.", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
        Spacer(Modifier.height(28.dp))
        FuelCard(Modifier.fillMaxWidth(), green = true) {
            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("This week", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    Text("Aug 17–23", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                }
                Spacer(Modifier.height(22.dp))
                Row(Modifier.fillMaxWidth().height(175.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    val values = listOf(1680, 1950, 1750, 2100, 1830, 1560, state.eaten())
                    listOf("M", "T", "W", "T", "F", "S", "S").forEachIndexed { index, label ->
                        Column(Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                            Box(Modifier.width(21.dp).height((values[index] / 2200f * 140).coerceIn(4f, 140f).dp).background(if (index == 6) F.Green else F.GreenDim, RoundedCornerShape(6.dp)))
                            Spacer(Modifier.height(12.dp))
                            Text(label, style = MaterialTheme.typography.labelMedium, color = if (index == 6) F.Green else F.Muted)
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("Small steps add up.", style = MaterialTheme.typography.titleSmall, color = F.Green)
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("Today, at a glance", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        FuelCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                ProgressMetric("Calories", "${state.eaten()} / ${state.calorieGoal} kcal", state.eaten().toFloat() / state.calorieGoal, F.Green)
                ProgressMetric("Protein", "${state.protein()} / 140 g", state.protein() / 140f, F.Protein)
                ProgressMetric("Water", "${state.waterMl} / 2400 ml", state.waterMl / 2400f, F.Fat)
            }
        }
        Spacer(Modifier.height(24.dp))
        GreenButton("View your goals", onGoals, outlined = true)
    }
}

@Composable
private fun ProgressMetric(label: String, value: String, progress: Float, color: androidx.compose.ui.graphics.Color) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.titleSmall)
            Text(value, style = MaterialTheme.typography.bodyMedium, color = F.Muted)
        }
        Spacer(Modifier.height(8.dp))
        MacroBar(progress, color)
    }
}

@Composable
fun ProfileScreen(state: DiaryState, onPanel: (Panel) -> Unit, onFood: (Food) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Your profile", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(29.dp))
        ProfileAvatar(Modifier.align(Alignment.CenterHorizontally), size = 76.dp)
        Spacer(Modifier.height(13.dp))
        Text("Arman", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.align(Alignment.CenterHorizontally))
        Text("Better food. Better you.", style = MaterialTheme.typography.bodyMedium, color = F.Muted, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(25.dp))
        SettingsRow(Icons.Outlined.Flag, "Daily goals", "${state.calorieGoal} kcal · 140 g protein") { onPanel(Panel.Goals) }
        SettingsRow(Icons.Outlined.NotificationsNone, "Your reminders", "A little nudge, a better habit") { onPanel(Panel.Notifications) }
        SettingsRow(Icons.Outlined.Info, "About Fuel", "Small steps. Big results.") { onPanel(Panel.About) }
        Spacer(Modifier.height(24.dp))
        Text("Your favorites", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        if (state.favorites.isEmpty()) {
            FuelCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp)) {
                    Icon(Icons.Outlined.FavoriteBorder, null, tint = F.Green)
                    Spacer(Modifier.height(10.dp))
                    Text("A place for your go-to meals", style = MaterialTheme.typography.titleSmall)
                    Text("Tap the heart on a food to save it here.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                }
            }
        } else state.favorites.forEach { id ->
            val food = foodById(id)
            FoodChoiceRow(food) { onFood(food) }
        }
        Spacer(Modifier.height(29.dp))
        Text("Fuel · Sample nutrition data", style = MaterialTheme.typography.bodySmall, color = F.Muted, modifier = Modifier.align(Alignment.CenterHorizontally))
    }
}

@Composable
internal fun SettingsRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.medium).clickable(onClick = onClick).padding(vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
        ColoredIcon(icon, F.Green, size = 43.dp)
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = F.Muted)
        }
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, Modifier.size(20.dp), tint = F.Muted)
    }
}

@Composable
internal fun FoodChoiceRow(food: Food, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.medium).clickable(onClick = onClick).padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        FoodPhoto(food, Modifier.size(57.dp).clip(MaterialTheme.shapes.small))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(food.name, style = MaterialTheme.typography.titleSmall)
            Text("${food.calories} kcal · ${food.portion}", style = MaterialTheme.typography.bodySmall, color = F.Muted)
        }
        Spacer(Modifier.width(8.dp))
        Icon(Icons.Outlined.AddCircleOutline, null, Modifier.size(24.dp), tint = F.Green)
    }
}
