package com.jhaisten.mergethreepoc.game.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.jhaisten.mergethreepoc.game.viewmodel.MergeGameViewModel
import com.jhaisten.mergethreepoc.ui.theme.MergeThreePOCTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GameBoardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMergeGameScreenRendersHeaderAndControls() {
        val viewModel = MergeGameViewModel()

        composeTestRule.setContent {
            MergeThreePOCTheme {
                MergeGameScreen(viewModel = viewModel)
            }
        }

        // Verify title
        composeTestRule.onNodeWithText("Merge Three POC").assertIsDisplayed()

        // Verify score display
        composeTestRule.onNodeWithText("SCORE").assertIsDisplayed()
        composeTestRule.onNodeWithText("BEST").assertIsDisplayed()

        // Verify spawn button
        composeTestRule.onNodeWithText("✨ Spawn Item (-1 Energy)").assertIsDisplayed()
    }
}
