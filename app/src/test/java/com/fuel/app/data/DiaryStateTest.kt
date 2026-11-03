package com.fuel.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DiaryStateTest {
    @Test fun referenceDayHasConsistentNutritionTotals() {
        val state = DiaryState()
        assertEquals(1269, state.eaten())
        assertEquals(931, state.calorieGoal - state.eaten())
        assertEquals(85, state.protein())
        assertEquals(131, state.carbs())
        assertEquals(45, state.fat())
        assertEquals(23, state.fibre())
    }

    @Test fun loggingServingsUpdatesOnlyTheChosenDayAndMeal() {
        val state = DiaryState()
        val chicken = foodById("chicken")
        state.changeQuantity(chicken, MealTime.Dinner, 2, day = 1)
        assertEquals(1269, state.eaten())
        assertEquals(1170, state.eaten(1))
        assertEquals(2, state.entries(1, MealTime.Dinner).single().quantity)
        assertTrue(state.entries(0, MealTime.Dinner).isEmpty())
    }

    @Test fun removingLastServingProducesAnEmptyMeal() {
        val state = DiaryState()
        state.changeQuantity(foodById("chicken"), MealTime.Lunch, -1)
        assertTrue(state.entries(meal = MealTime.Lunch).isEmpty())
        assertEquals(684, state.eaten())
        state.changeQuantity(foodById("chicken"), MealTime.Lunch, -1)
        assertEquals(0, state.quantity(foodById("chicken"), MealTime.Lunch))
    }

    @Test fun waterAndFavoritesRemainBoundedAndReversible() {
        val state = DiaryState()
        state.addWater()
        assertEquals(1800, state.waterMl)
        repeat(30) { state.addWater() }
        assertEquals(4800, state.waterMl)
        val food = foodById("oats")
        state.toggleFavorite(food)
        assertEquals(listOf("oats"), state.favorites.toList())
        state.toggleFavorite(food)
        assertTrue(state.favorites.isEmpty())
    }
}
