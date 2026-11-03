package com.fuel.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fuel.app.data.Food
import com.fuel.app.data.foodById
import com.fuel.app.ui.theme.FuelColors as F
import com.fuel.app.ui.theme.FuelTheme

@Composable
fun FoodDetailScreen(food: Food, favorite: Boolean, onBack: () -> Unit, onFavorite: () -> Unit, onLog: (Int) -> Unit) {
    var servings by rememberSaveable(food.id) { mutableIntStateOf(1) }
    var menu by remember { mutableStateOf(false) }
    var showInfo by remember { mutableStateOf(false) }
    Scaffold(
        containerColor = F.Background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            Box(Modifier.fillMaxWidth().background(F.Background).navigationBarsPadding().padding(horizontal = 20.dp, vertical = 11.dp)) {
                GreenButton("Log meal", { onLog(servings) }, icon = Icons.Filled.CheckCircle, outlined = true)
            }
        },
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
            Box(Modifier.fillMaxWidth().height(250.dp)) {
                FoodPhoto(food, Modifier.fillMaxSize())
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(alpha = .42f), Color.Transparent, F.Background.copy(alpha = .08f)))))
                Row(Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    PhotoIconButton(Icons.AutoMirrored.Outlined.ArrowBack, "Back", onBack)
                    Spacer(Modifier.weight(1f))
                    PhotoIconButton(if (favorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder, if (favorite) "Remove from favorites" else "Add to favorites", onFavorite, if (favorite) F.Green else F.Text)
                    Spacer(Modifier.width(8.dp))
                    Box {
                        PhotoIconButton(Icons.Outlined.MoreHoriz, "More meal options", { menu = true })
                        DropdownMenu(menu, { menu = false }) {
                            DropdownMenuItem(text = { Text("About this food") }, onClick = { showInfo = true; menu = false })
                            DropdownMenuItem(text = { Text(if (favorite) "Remove favorite" else "Save to favorites") }, onClick = { onFavorite(); menu = false })
                        }
                    }
                }
            }
            Column(Modifier.padding(horizontal = 20.dp).padding(top = 16.dp, bottom = 12.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(food.name, style = MaterialTheme.typography.headlineSmall)
                        Spacer(Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(food.portion, style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                            Text("  ·  ", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                            Icon(Icons.Filled.CheckCircle, null, Modifier.size(14.dp), tint = F.Green)
                            Spacer(Modifier.width(4.dp))
                            Text("verified", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
                        }
                    }
                    Spacer(Modifier.width(9.dp))
                    Surface(shape = MaterialTheme.shapes.small, color = F.GreenSurface) {
                        Column(Modifier.padding(horizontal = 9.dp, vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(food.healthScore.toString(), style = MaterialTheme.typography.titleSmall, color = F.Green)
                            Text("HEALTH", style = MaterialTheme.typography.labelSmall, color = F.Green)
                        }
                    }
                }
                Spacer(Modifier.height(19.dp))
                FuelCard(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(start = 15.dp, end = 7.dp, top = 2.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("Servings", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                        QuantityControl(servings, { servings = (servings - 1).coerceAtLeast(1) }, { servings = (servings + 1).coerceAtMost(20) }, food.name, minimum = 1)
                    }
                }
                Spacer(Modifier.height(14.dp))
                FuelCard(Modifier.fillMaxWidth()) {
                    Row(Modifier.height(IntrinsicSize.Min).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.width(91.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Filled.LocalFireDepartment, null, Modifier.size(29.dp), tint = F.Orange)
                            Spacer(Modifier.height(7.dp))
                            Text((food.calories * servings).toString(), style = MaterialTheme.typography.displaySmall)
                            Text("kcal", style = MaterialTheme.typography.bodyMedium)
                            Text("Total calories", style = MaterialTheme.typography.bodySmall, color = F.Muted)
                        }
                        VerticalDivider(Modifier.fillMaxHeight().padding(horizontal = 10.dp), color = F.Border)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            NutrientBar("Protein", food.protein * servings, 120, F.Protein)
                            NutrientBar("Carbs", food.carbs * servings, 120, F.Carbs)
                            NutrientBar("Fat", food.fat * servings, 60, F.Fat)
                            NutrientBar("Fibre", food.fibre * servings, 24, F.Fibre)
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NutritionStat("Glycemic Index", "Low · 38", Modifier.weight(1.15f))
                    NutritionStat("Sugar", "${food.sugar * servings} g", Modifier.weight(1f))
                    NutritionStat("Sodium", "${food.sodium * servings} mg", Modifier.weight(1f))
                }
                Spacer(Modifier.height(18.dp))
                Text("VITAMINS & MINERALS", style = MaterialTheme.typography.labelMedium, color = F.Muted)
                Spacer(Modifier.height(12.dp))
                listOf("Vitamin C" to 62, "Vitamin B12" to 84, "Iron" to 34, "Calcium" to 22, "Potassium" to 43).forEach { (name, percent) ->
                    Row(Modifier.fillMaxWidth().padding(bottom = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(name, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.width(91.dp))
                        MacroBar((percent * servings) / 100f, F.Fibre, Modifier.weight(1f))
                        Text("${percent * servings}%", style = MaterialTheme.typography.bodySmall, color = F.Muted, modifier = Modifier.width(39.dp), textAlign = androidx.compose.ui.text.style.TextAlign.End)
                    }
                }
            }
        }
    }
    if (showInfo) AlertDialog(
        onDismissRequest = { showInfo = false },
        title = { Text("About this food") },
        text = { Text("This is a sample food entry for exploring Fuel. Nutrition, health score, verification, and vitamin values are illustrative.") },
        confirmButton = { TextButton({ showInfo = false }) { Text("Got it") } },
    )
}

@Composable
private fun PhotoIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, description: String, onClick: () -> Unit, tint: Color = F.Text) {
    IconButton(onClick, Modifier.size(44.dp).background(F.Surface.copy(alpha = .75f), CircleShape)) { Icon(icon, description, Modifier.size(23.dp), tint = tint) }
}

@Composable
private fun NutrientBar(label: String, value: Int, goal: Int, color: Color) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Text("$value g", style = MaterialTheme.typography.bodySmall, color = F.Muted)
        }
        Spacer(Modifier.height(3.dp))
        MacroBar(value.toFloat() / goal, color)
    }
}

@Composable
private fun NutritionStat(label: String, value: String, modifier: Modifier) {
    FuelCard(modifier) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = F.Muted)
            Spacer(Modifier.height(5.dp))
            Text(value, style = MaterialTheme.typography.titleSmall)
        }
    }
}

@Preview(name = "03 · Food details", widthDp = 411, heightDp = 891, showSystemUi = true)
@Composable
private fun DetailPreview() { FuelTheme { FoodDetailScreen(foodById("chicken"), false, {}, {}, {}) } }
