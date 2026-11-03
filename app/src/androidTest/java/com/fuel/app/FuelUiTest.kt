package com.fuel.app

import android.graphics.Bitmap
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import java.io.File

class FuelUiTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun exploreReferenceScreensAndLogAMeal() {
        compose.onNodeWithText("931").assertIsDisplayed()
        capture("01-dashboard")
        compose.onNodeWithText("Meals").performClick()
        compose.onNodeWithText("Today’s meals").assertIsDisplayed()
        capture("02-meals")
        compose.onNodeWithText("Grilled Chicken Power Bowl").performScrollTo().performClick()
        compose.onNodeWithText("Log meal").assertIsDisplayed()
        capture("03-food-detail")
        compose.onNodeWithContentDescription("Add to favorites").performClick()
        compose.onNodeWithContentDescription("Remove from favorites").assertIsDisplayed()
        compose.onNodeWithContentDescription("Add one serving of Grilled Chicken Power Bowl").performScrollTo().performClick()
        compose.onNodeWithText("1170").assertIsDisplayed()
        compose.onNodeWithText("Log meal").performClick()
        compose.onNodeWithText("Today’s meals").assertIsDisplayed()

        compose.onNodeWithText("Home").performClick()
        compose.onNodeWithText("0").assertIsDisplayed()
        compose.onNodeWithText("+ 300 ml").performScrollTo().performClick()
        compose.onNodeWithText("1.8").assertIsDisplayed()
    }

    @Test fun repeatedFoodLogsBackIntoTheSelectedMealGroup() {
        compose.onNodeWithText("Meals").performClick()
        compose.onNodeWithText("Tap + to add your dinner.").performScrollTo().performClick()
        compose.onNodeWithText("585 kcal · 1 bowl · 420 g").performClick()
        compose.onNodeWithText("Log meal").performClick()
        compose.waitUntil(timeoutMillis = 8_000) {
            compose.onAllNodesWithText("1 serving added to dinner").fetchSemanticsNodes().isEmpty()
        }
        compose.onNodeWithContentDescription("View Grilled Chicken Power Bowl for Dinner").performScrollTo().performClick()
        compose.onNodeWithText("Log meal").performClick()
        compose.onNodeWithText("1170 kcal").performScrollTo().assertIsDisplayed()
    }

    private fun capture(name: String) {
        compose.waitForIdle()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        instrumentation.waitForIdleSync()
        // Let the physical display present the Compose frame before screen capture.
        Thread.sleep(300)
        val directory = File(instrumentation.targetContext.getExternalFilesDir(null), "screenshots").apply { mkdirs() }
        val screenshot = checkNotNull(instrumentation.uiAutomation.takeScreenshot())
        File(directory, "$name.png").outputStream().use { screenshot.compress(Bitmap.CompressFormat.PNG, 100, it) }
        screenshot.recycle()
    }
}
