package com.fuel.app.data

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.setValue

private val initialPortions = mapOf("0/Breakfast/oats" to 1, "0/Breakfast/yogurt" to 1, "0/Lunch/chicken" to 1, "0/Snacks/almonds" to 1)

@Stable
class DiaryState(
    initial: Map<String, Int> = initialPortions,
    water: Int = 1500,
    goal: Int = 2200,
    favorites: List<String> = emptyList(),
) {
    val portions = mutableStateMapOf<String, Int>().apply { putAll(initial) }
    var waterMl by mutableIntStateOf(water)
    var calorieGoal by mutableIntStateOf(goal)
    val favorites = mutableStateListOf<String>().apply { addAll(favorites) }

    fun entries(day: Int = 0, meal: MealTime? = null): List<LoggedFood> = portions.mapNotNull { (key, quantity) ->
        val parts = key.split('/')
        if (parts[0].toInt() != day || quantity <= 0 || (meal != null && parts[1] != meal.name)) null
        else LoggedFood(foodById(parts[2]), MealTime.valueOf(parts[1]), quantity)
    }.sortedWith(compareBy<LoggedFood> { it.meal.ordinal }.thenBy { foods.indexOf(it.food) })

    fun quantity(food: Food, meal: MealTime, day: Int = 0) = portions["$day/${meal.name}/${food.id}"] ?: 0

    fun changeQuantity(food: Food, meal: MealTime, change: Int, day: Int = 0) {
        val key = "$day/${meal.name}/${food.id}"
        val updated = ((portions[key] ?: 0) + change).coerceIn(0, 20)
        if (updated == 0) portions.remove(key) else portions[key] = updated
    }

    fun eaten(day: Int = 0) = entries(day).sumOf { it.food.calories * it.quantity }
    fun protein(day: Int = 0) = entries(day).sumOf { it.food.protein * it.quantity }
    fun carbs(day: Int = 0) = entries(day).sumOf { it.food.carbs * it.quantity }
    fun fat(day: Int = 0) = entries(day).sumOf { it.food.fat * it.quantity }
    fun fibre(day: Int = 0) = entries(day).sumOf { it.food.fibre * it.quantity }
    fun addWater() { waterMl = (waterMl + 300).coerceAtMost(4800) }
    fun toggleFavorite(food: Food) { if (food.id in favorites) favorites.remove(food.id) else favorites.add(food.id) }

    companion object {
        val Saver = mapSaver(
            save = { state -> mapOf(
                "water" to state.waterMl,
                "goal" to state.calorieGoal,
                "portions" to state.portions.entries.joinToString(";") { "${it.key}=${it.value}" },
                "favorites" to state.favorites.joinToString(","),
            ) },
            restore = { values -> DiaryState(
                initial = (values["portions"] as String).split(';').filter { it.isNotEmpty() }.associate { entry -> entry.substringBefore('=') to entry.substringAfter('=').toInt() },
                water = values["water"] as Int,
                goal = values["goal"] as Int,
                favorites = (values["favorites"] as String).split(',').filter { it.isNotEmpty() },
            ) },
        )
    }
}
