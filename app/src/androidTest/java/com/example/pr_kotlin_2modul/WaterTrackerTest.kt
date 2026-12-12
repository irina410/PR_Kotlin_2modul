package com.example.pr_kotlin_2modul

import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun addPortions(count: Int) {
        repeat(count) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
    }

    private fun finishDay() {
        composeTestRule.onNodeWithText("Завершить день").performClick()
    }

    private fun assertStreakShown(days: Int) {
        composeTestRule
            .onNodeWithText("Дней подряд (1500 мл и больше): $days")
            .assertIsDisplayed()
    }

    // 1. Кнопка добавления жидкости: есть на экране и увеличивает счётчик
    @Test
    fun addWaterButton_isDisplayed_andAdds250Ml() {
        composeTestRule.onNodeWithText("+250 мл")
            .assertIsDisplayed()
            .assertHasClickAction()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()

        addPortions(1)
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()

        addPortions(1)
        composeTestRule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    // 2. Кнопка «Завершить день»: есть на экране и обнуляет счётчик воды
    @Test
    fun finishDayButton_isDisplayed_andResetsWaterCounter() {
        composeTestRule.onNodeWithText("Завершить день")
            .assertIsDisplayed()
            .assertHasClickAction()

        addPortions(2)
        composeTestRule.onNodeWithText("500 мл").assertIsDisplayed()

        finishDay()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    // 2. Норма выполнена (ровно 1500 мл): серия увеличивается
    @Test
    fun finishDayButton_withDailyNorm_incrementsStreak() {
        addPortions(6)
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()

        finishDay()
        assertStreakShown(1)
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    // 2. Норма не выполнена (1250 мл): серия обнуляется
    @Test
    fun finishDayButton_belowDailyNorm_resetsStreak() {
        addPortions(6)
        finishDay()
        assertStreakShown(1)

        addPortions(5)
        composeTestRule.onNodeWithText("1250 мл").assertIsDisplayed()
        finishDay()
        assertStreakShown(0)
    }

    // 3. Текст с количеством дней: начальное значение
    @Test
    fun streakText_isDisplayed_withInitialValue() {
        assertStreakShown(0)
    }

    // 3. Текст с количеством дней: растёт, пока норма выполняется
    @Test
    fun streakText_showsConsecutiveDays() {
        for (day in 1..3) {
            addPortions(6)
            finishDay()
            assertStreakShown(day)
        }
    }
}
