package com.fuel.app.data

import androidx.annotation.DrawableRes
import com.fuel.app.R

enum class Destination(val label: String) { Home("Home"), Meals("Meals"), Progress("Progress"), Profile("Profile") }
enum class MealTime(val title: String) { Breakfast("Breakfast"), Lunch("Lunch"), Dinner("Dinner"), Snacks("Snacks") }
enum class Panel { Search, AddFood, Scan, Voice, Notifications, MacroDetails, Goals, About }

data class Food(
    val id: String,
    val name: String,
    val portion: String,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int,
    val fibre: Int,
    val meal: MealTime,
    @param:DrawableRes val image: Int?,
    val sugar: Int,
    val sodium: Int,
    val healthScore: Int,
)

val foods = listOf(
    Food("oats", "Overnight Oats & Berries", "1 bowl · 240 g", 340, 14, 52, 9, 8, MealTime.Breakfast, R.drawable.overnight_oats, 12, 90, 92),
    Food("yogurt", "Greek Yogurt & Honey", "170 g cup", 180, 17, 19, 4, 0, MealTime.Breakfast, R.drawable.greek_yogurt, 16, 60, 85),
    Food("chicken", "Grilled Chicken Power Bowl", "1 bowl · 420 g", 585, 48, 54, 18, 11, MealTime.Lunch, R.drawable.chicken_bowl, 7, 480, 88),
    Food("almonds", "A Handful of Almonds", "1 handful · 28 g", 164, 6, 6, 14, 4, MealTime.Snacks, null, 1, 0, 90),
)

fun foodById(id: String) = foods.firstOrNull { it.id == id } ?: foods[2]

data class LoggedFood(val food: Food, val meal: MealTime, val quantity: Int)
