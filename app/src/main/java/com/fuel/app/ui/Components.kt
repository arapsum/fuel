package com.fuel.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.LocalDining
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fuel.app.data.Food
import com.fuel.app.ui.theme.FuelColors as F

@Composable
fun FuelCard(modifier: Modifier = Modifier, green: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = if (green) F.GreenSurface else F.Surface,
        border = BorderStroke(1.dp, F.Border),
    ) { Column(content = content) }
}

@Composable
fun FoodPhoto(food: Food, modifier: Modifier = Modifier) {
    if (food.image != null) Image(painterResource(food.image), food.name, modifier, contentScale = ContentScale.Crop)
    else Box(modifier.background(F.GreenDim), contentAlignment = Alignment.Center) {
        Icon(Icons.Outlined.LocalDining, food.name, Modifier.size(28.dp), tint = F.Carbs)
    }
}

@Composable
fun ProfileAvatar(modifier: Modifier = Modifier, size: Dp = 44.dp) {
    Box(modifier.size(size).background(Brush.linearGradient(listOf(Color(0xFF43614B), Color(0xFF15332B))), CircleShape), contentAlignment = Alignment.Center) {
        Text("A", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = F.Green)
    }
}

@Composable
fun ColoredIcon(icon: ImageVector, color: Color, modifier: Modifier = Modifier, size: Dp = 36.dp) {
    Box(modifier.size(size).background(color.copy(alpha = .13f), CircleShape), contentAlignment = Alignment.Center) {
        Icon(icon, null, Modifier.size(size * .56f), tint = color)
    }
}

@Composable
fun MacroBar(progress: Float, color: Color, modifier: Modifier = Modifier) {
    LinearProgressIndicator(
        progress = { progress.coerceIn(0f, 1f) },
        modifier = modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
        color = color,
        trackColor = F.Track,
        strokeCap = StrokeCap.Round,
        gapSize = 0.dp,
        drawStopIndicator = {},
    )
}

@Composable
fun QuantityControl(quantity: Int, onMinus: () -> Unit, onPlus: () -> Unit, name: String, modifier: Modifier = Modifier, minimum: Int = 0) {
    Row(modifier.heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onMinus, modifier = Modifier.size(48.dp), enabled = quantity > minimum) {
            Box(Modifier.size(27.dp).background(F.Track, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Remove, "Remove one serving of $name", Modifier.size(16.dp), tint = if (quantity > minimum) F.Text else F.Faint)
            }
        }
        Text(quantity.toString(), style = MaterialTheme.typography.titleSmall, modifier = Modifier.widthIn(min = 15.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        IconButton(onPlus, modifier = Modifier.size(48.dp), enabled = quantity < 20) {
            Box(Modifier.size(27.dp).background(F.GreenDim, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Add, "Add one serving of $name", Modifier.size(16.dp), tint = F.Green)
            }
        }
    }
}

@Composable
fun NutritionRing(progress: Float, value: String, label: String, modifier: Modifier = Modifier, strokeWidth: Dp = 13.dp) {
    Box(modifier.semantics { contentDescription = "$value $label" }, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val padding = stroke / 2 + 4.dp.toPx()
            val arcSize = Size(size.width - padding * 2, size.height - padding * 2)
            drawArc(F.Track, -90f, 360f, false, Offset(padding, padding), arcSize, style = Stroke(stroke))
            if (progress > 0) drawArc(
                Brush.sweepGradient(listOf(F.Green, Color(0xFF30EE4D), F.Green)),
                -85f, 350f * progress.coerceIn(0f, 1f), false,
                Offset(padding, padding), arcSize, style = Stroke(stroke, cap = StrokeCap.Round),
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.displaySmall)
            Text(label, style = MaterialTheme.typography.bodyMedium, color = F.Muted)
        }
    }
}

@Composable
fun GreenButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null, outlined: Boolean = false) {
    Button(
        onClick,
        modifier.fillMaxWidth().heightIn(min = 54.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = if (outlined) F.GreenDim.copy(alpha = .65f) else F.Green, contentColor = if (outlined) F.Text else F.Background),
        border = if (outlined) BorderStroke(1.dp, F.Green) else null,
    ) {
        if (icon != null) { Icon(icon, null, Modifier.size(20.dp), tint = if (outlined) F.Green else F.Background); Spacer(Modifier.width(9.dp)) }
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun LeafAccent(modifier: Modifier = Modifier) { Icon(Icons.Outlined.Eco, null, modifier, tint = F.Green) }
