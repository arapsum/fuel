package com.fuel.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fuel.app.data.DiaryState
import com.fuel.app.data.Panel
import com.fuel.app.ui.theme.FuelColors as F
import com.fuel.app.ui.theme.FuelTheme
import kotlin.math.roundToInt

@Composable
fun HomeScreen(state: DiaryState, onPanel: (Panel) -> Unit, onWater: () -> Unit, onProfile: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp).padding(top = 15.dp, bottom = 14.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Good morning,", style = MaterialTheme.typography.bodyLarge, color = F.Muted)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Arman", style = MaterialTheme.typography.displaySmall)
                    Spacer(Modifier.width(7.dp))
                    LeafAccent(Modifier.size(25.dp))
                }
                Text("Small steps. Big results.", style = MaterialTheme.typography.bodyMedium, color = F.Muted)
            }
            Box {
                IconButton({ onPanel(Panel.Notifications) }) { Icon(Icons.Outlined.NotificationsNone, "Notifications", Modifier.size(24.dp)) }
                Box(Modifier.align(Alignment.TopEnd).padding(top = 9.dp, end = 11.dp).size(7.dp).background(F.Green, CircleShape))
            }
            Spacer(Modifier.width(7.dp))
            ProfileAvatar(Modifier.semantics { contentDescription = "Open profile"; role = Role.Button }.clip(CircleShape).clickable(onClickLabel = "Open profile", onClick = onProfile), size = 48.dp)
        }
        Spacer(Modifier.height(21.dp))
        EnergyCard(state)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(11.dp)) {
            ActionCard("Scan food", Icons.Filled.CameraAlt, F.Green, Modifier.weight(1f)) { onPanel(Panel.Scan) }
            ActionCard("Search", Icons.Outlined.Search, F.Green, Modifier.weight(1f)) { onPanel(Panel.Search) }
            ActionCard("Voice log", Icons.Outlined.Mic, F.Fat, Modifier.weight(1f)) { onPanel(Panel.Voice) }
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MacroSplitCard(state, Modifier.weight(1.3f)) { onPanel(Panel.MacroDetails) }
            WaterCard(state.waterMl, onWater, Modifier.weight(1f))
        }
    }
}

@Composable
private fun EnergyCard(state: DiaryState) {
    FuelCard(green = true, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(13.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                NutritionRing(
                    progress = state.eaten().toFloat() / state.calorieGoal,
                    value = (state.calorieGoal - state.eaten()).coerceAtLeast(0).toString(),
                    label = "kcal left",
                    modifier = Modifier.size(143.dp),
                )
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    EnergyMetric(Icons.Outlined.WbSunny, "Eaten", state.eaten().toString(), F.Green)
                    EnergyMetric(Icons.Outlined.LocalFireDepartment, "Burned", "410", F.Orange)
                    EnergyMetric(Icons.Outlined.Spa, "Fibre", "${state.fibre()} g", F.Purple)
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                MacroTile("Protein", state.protein(), 140, Icons.Outlined.FitnessCenter, F.Protein, Modifier.weight(1f))
                MacroTile("Carbs", state.carbs(), 220, Icons.Outlined.Grain, F.Carbs, Modifier.weight(1f))
                MacroTile("Fat", state.fat(), 73, Icons.Filled.WaterDrop, F.Fat, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun EnergyMetric(icon: ImageVector, label: String, value: String, color: Color) {
    Surface(shape = MaterialTheme.shapes.small, color = F.Background.copy(alpha = .3f), border = androidx.compose.foundation.BorderStroke(1.dp, F.Border.copy(alpha = .5f))) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 7.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, Modifier.size(18.dp), tint = color)
            Spacer(Modifier.width(7.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, color = F.Muted, modifier = Modifier.weight(1f))
            Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun MacroTile(label: String, value: Int, goal: Int, icon: ImageVector, color: Color, modifier: Modifier) {
    Surface(modifier, shape = MaterialTheme.shapes.medium, color = F.Surface, border = androidx.compose.foundation.BorderStroke(1.dp, F.Border)) {
        Column(Modifier.padding(horizontal = 9.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, Modifier.size(15.dp), tint = color)
                Spacer(Modifier.width(5.dp))
                Text(label, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(5.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(value.toString(), style = MaterialTheme.typography.titleMedium)
                Text(" / ${goal}g", style = MaterialTheme.typography.bodySmall, color = F.Muted, modifier = Modifier.padding(bottom = 2.dp))
            }
            Spacer(Modifier.height(6.dp))
            MacroBar(value.toFloat() / goal, color)
        }
    }
}

@Composable
private fun ActionCard(label: String, icon: ImageVector, color: Color, modifier: Modifier, onClick: () -> Unit) {
    FuelCard(modifier.height(103.dp).clip(MaterialTheme.shapes.large).clickable(onClick = onClick), green = true) {
        Column(Modifier.fillMaxSize().padding(13.dp), verticalArrangement = Arrangement.SpaceBetween) {
            ColoredIcon(icon, color, size = 37.dp)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(label, style = MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
                Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, Modifier.size(16.dp), tint = F.Muted)
            }
        }
    }
}

@Composable
private fun MacroSplitCard(state: DiaryState, modifier: Modifier, onClick: () -> Unit) {
    val values = listOf(state.protein() * 4f, state.carbs() * 4f, state.fat() * 9f)
    val total = values.sum().coerceAtLeast(1f)
    val colors = listOf(F.Protein, F.Carbs, F.Fat)
    FuelCard(modifier.height(169.dp)) {
        Column(Modifier.fillMaxSize().padding(12.dp)) {
            Text("Macro split", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Canvas(Modifier.size(72.dp).semantics { contentDescription = "Macro split: protein, carbs, and fat" }) {
                    val stroke = 11.dp.toPx()
                    val padding = stroke / 2
                    var start = -90f
                    values.forEachIndexed { index, value ->
                        val sweep = value / total * 360
                        drawArc(colors[index], start, sweep, false, Offset(padding, padding), Size(size.width - stroke, size.height - stroke), style = Stroke(stroke))
                        start += sweep
                    }
                }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    listOf("Protein", "Carbs", "Fat").forEachIndexed { index, name ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(7.dp).background(colors[index], CircleShape))
                            Spacer(Modifier.width(5.dp))
                            Text(name, style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
                            Text("${(values[index] / total * 100).roundToInt()}%", style = MaterialTheme.typography.labelSmall, color = F.Muted)
                        }
                    }
                }
            }
            TextButton(onClick, Modifier.fillMaxWidth().height(34.dp), contentPadding = PaddingValues(0.dp), colors = ButtonDefaults.textButtonColors(containerColor = F.Raised)) {
                Text("View details", style = MaterialTheme.typography.labelSmall, color = F.Text)
            }
        }
    }
}

@Composable
private fun WaterCard(waterMl: Int, onAdd: () -> Unit, modifier: Modifier) {
    FuelCard(modifier.height(169.dp)) {
        Column(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.WaterDrop, null, Modifier.size(21.dp), tint = F.Fat)
                Spacer(Modifier.width(6.dp))
                Text("Water", style = MaterialTheme.typography.bodyMedium)
            }
            Row(verticalAlignment = Alignment.Bottom) {
                Text("%.1f".format(java.util.Locale.US, waterMl / 1000f), style = MaterialTheme.typography.titleLarge)
                Text(" / 2.4 L", style = MaterialTheme.typography.bodySmall, color = F.Muted, modifier = Modifier.padding(bottom = 2.dp))
            }
            Row(Modifier.fillMaxWidth().height(22.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(8) { index -> Box(Modifier.weight(1f).fillMaxHeight().background(if (index < (waterMl / 300)) F.Fat else F.Track, CircleShape)) }
            }
            FilledTonalButton(onAdd, Modifier.fillMaxWidth().height(35.dp), contentPadding = PaddingValues(0.dp), colors = ButtonDefaults.filledTonalButtonColors(containerColor = F.GreenDim, contentColor = F.Green)) {
                Text("+ 300 ml", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Preview(name = "01 · Dashboard", widthDp = 411, heightDp = 891, showSystemUi = true)
@Composable
private fun HomePreview() { FuelTheme { PreviewShell { HomeScreen(DiaryState(), {}, {}, {}) } } }
