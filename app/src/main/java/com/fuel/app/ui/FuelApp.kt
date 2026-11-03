package com.fuel.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.fuel.app.data.*
import com.fuel.app.ui.theme.FuelColors as F
import kotlinx.coroutines.launch

@Composable
fun FuelApp() {
    val diary = rememberSaveable(saver = DiaryState.Saver) { DiaryState() }
    var destination by rememberSaveable { mutableStateOf(Destination.Home) }
    var selectedFood by rememberSaveable { mutableStateOf<String?>(null) }
    var meal by rememberSaveable { mutableStateOf(MealTime.Lunch) }
    var day by rememberSaveable { mutableIntStateOf(0) }
    var panel by rememberSaveable { mutableStateOf<Panel?>(null) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val destinationState = rememberSaveableStateHolder()
    val openFood: (Food) -> Unit = { food ->
        if (destination != Destination.Meals) meal = food.meal
        selectedFood = food.id
        panel = null
    }

    BackHandler(enabled = selectedFood != null || destination != Destination.Home) {
        if (selectedFood != null) selectedFood = null else destination = Destination.Home
    }

    Surface(Modifier.fillMaxSize(), color = F.Background) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val expanded = maxWidth >= 700.dp
            if (selectedFood != null) {
                val food = foodById(selectedFood!!)
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                    Box(Modifier.widthIn(max = 540.dp).fillMaxHeight()) {
                        FoodDetailScreen(food, food.id in diary.favorites, { selectedFood = null }, { diary.toggleFavorite(food) }) { servings ->
                            diary.changeQuantity(food, meal, servings, if (destination == Destination.Meals) day else 0)
                            selectedFood = null
                            scope.launch { snackbar.showSnackbar("$servings ${if (servings == 1) "serving" else "servings"} added to ${meal.title.lowercase()}") }
                        }
                    }
                }
            } else {
                Scaffold(
                    containerColor = F.Background,
                    contentWindowInsets = WindowInsets.statusBars,
                    snackbarHost = { SnackbarHost(snackbar) },
                    bottomBar = { if (!expanded) FuelBottomBar(destination, { destination = it }, { meal = MealTime.Lunch; panel = Panel.Scan }) },
                ) { padding ->
                    Row(Modifier.fillMaxSize().padding(padding)) {
                        if (expanded) NavigationRail(containerColor = F.Background, modifier = Modifier.fillMaxHeight(), header = { LeafAccent(Modifier.padding(vertical = 22.dp).size(36.dp)) }) {
                            Destination.entries.forEach { item ->
                                NavigationRailItem(
                                    destination == item, { destination = item },
                                    icon = { Icon(tabIcon(item, destination == item), item.label) }, label = { Text(item.label) },
                                )
                            }
                        }
                        Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
                            Box(Modifier.widthIn(max = 540.dp).fillMaxHeight()) {
                                Crossfade(destination, animationSpec = tween(180), label = "Destination") { screen ->
                                    destinationState.SaveableStateProvider(screen.name) {
                                    when (screen) {
                                        Destination.Home -> HomeScreen(diary, { panel = it; meal = MealTime.Lunch }, {
                                            diary.addWater()
                                            scope.launch { snackbar.showSnackbar("300 ml of water added") }
                                        }, { destination = Destination.Profile })
                                        Destination.Meals -> MealsScreen(diary, day, { day = it }, { food, time -> meal = time; openFood(food) }, { time -> meal = time; panel = Panel.AddFood })
                                        Destination.Progress -> ProgressScreen(diary) { panel = Panel.Goals }
                                        Destination.Profile -> ProfileScreen(diary, { panel = it }, { food -> meal = food.meal; openFood(food) })
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        panel?.let { active ->
            FuelBottomSheet(active, diary, meal, onDismiss = { panel = null }, onFood = openFood, onDone = { message ->
                panel = null
                scope.launch { snackbar.showSnackbar(message) }
            })
        }
    }
}

private fun tabIcon(item: Destination, selected: Boolean): ImageVector = when (item) {
    Destination.Home -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
    Destination.Meals -> Icons.Outlined.Restaurant
    Destination.Progress -> Icons.Outlined.BarChart
    Destination.Profile -> Icons.Outlined.Person
}

@Composable
fun FuelBottomBar(selected: Destination, onSelect: (Destination) -> Unit, onScan: () -> Unit = {}) {
    Box(Modifier.fillMaxWidth().background(F.Background).navigationBarsPadding().padding(horizontal = 14.dp, vertical = 8.dp)) {
        Surface(shape = CircleShape, color = F.Surface, border = BorderStroke(1.dp, F.Border)) {
            Row(Modifier.fillMaxWidth().height(74.dp).padding(horizontal = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                Destination.entries.take(2).forEach { item -> NavItem(item, selected == item, { onSelect(item) }, Modifier.weight(1f)) }
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    FloatingActionButton(onScan, Modifier.size(54.dp), shape = CircleShape, containerColor = F.Green, contentColor = F.Background, elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp)) {
                        Icon(Icons.Filled.CameraAlt, "Scan a meal", Modifier.size(29.dp))
                    }
                }
                Destination.entries.drop(2).forEach { item -> NavItem(item, selected == item, { onSelect(item) }, Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun NavItem(item: Destination, active: Boolean, onClick: () -> Unit, modifier: Modifier) {
    TextButton(onClick, modifier.height(67.dp).semantics { selected = active; role = Role.Tab }, contentPadding = PaddingValues(0.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(tabIcon(item, active), null, Modifier.size(24.dp), tint = if (active) F.Green else F.Faint)
            Spacer(Modifier.height(3.dp))
            Text(item.label, style = MaterialTheme.typography.labelSmall, color = if (active) F.Green else F.Muted)
            Spacer(Modifier.height(5.dp))
            Box(Modifier.width(27.dp).height(2.dp).background(if (active) F.Green else Color.Transparent, CircleShape))
        }
    }
}

@Composable
internal fun PreviewShell(destination: Destination = Destination.Home, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize().background(F.Background)) {
        Box(Modifier.weight(1f)) { content() }
        FuelBottomBar(destination, {})
    }
}
