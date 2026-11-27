package com.example.pricticemodel2

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.StateRestorationTester
import org.junit.Rule
import org.junit.Test

//Задание 9
class WaterTrackerUiTest {

    @get:Rule
    val rule = createComposeRule()

    private fun streakText(n: Int) = "Дней подряд с нормой от 1500 мл: $n"

    private fun addWater(times: Int) = repeat(times) {
        rule.onNodeWithText("+250 мл").performClick()
    }

    private fun finishDay() = rule.onNodeWithText("Завершить день").performClick()

    @Test
    fun addWater_twoClicks_showsAccumulatedVolume() {
        rule.setContent { WaterTracker() }
        rule.onNodeWithText("+250 мл").assertIsDisplayed()
        rule.onNodeWithText("Завершить день").assertIsDisplayed()

        rule.onNodeWithText("+250 мл").performClick()
        rule.onNodeWithText("250 мл").assertIsDisplayed()
        rule.onNodeWithText("+250 мл").performClick()
        rule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun finishDay_at1500_resetsVolumeAndIncrementsStreak() {
        rule.setContent { WaterTracker() }
        addWater(6)
        rule.onNodeWithText("1500 мл").assertIsDisplayed()
        finishDay()
        rule.onNodeWithText("0 мл").assertIsDisplayed()
        rule.onNodeWithText(streakText(1)).assertIsDisplayed()
    }

    @Test
    fun twoSuccessfulDays_streakBecomesTwo() {
        rule.setContent { WaterTracker() }
        addWater(6); finishDay()
        addWater(6); finishDay()
        rule.onNodeWithText(streakText(2)).assertIsDisplayed()
    }

    @Test
    fun insufficientVolume_1250_resetsStreakFromThree() {
        rule.setContent { WaterTracker(initialDays = 3) }
        rule.onNodeWithText(streakText(3)).assertIsDisplayed()
        addWater(5)
        rule.onNodeWithText("1250 мл").assertIsDisplayed()
        finishDay()
        rule.onNodeWithText(streakText(0)).assertIsDisplayed()
        rule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun dayWithoutWater_resetsStreakFromTwo() {
        rule.setContent { WaterTracker(initialDays = 2) }
        finishDay()
        rule.onNodeWithText(streakText(0)).assertIsDisplayed()
    }

    @Test
    fun stateRestoration_keepsVolumeAndStreak() {
        val tester = StateRestorationTester(rule)
        tester.setContent { WaterTracker(initialDays = 2) }
        addWater(1)
        tester.emulateSavedInstanceStateRestore()
        rule.onNodeWithText("250 мл").assertIsDisplayed()
        rule.onNodeWithText(streakText(2)).assertIsDisplayed()
    }
}
