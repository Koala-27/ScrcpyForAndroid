package io.github.miuzarte.scrcpyforandroid

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.click
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainNavigationTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun mainNavigationShowsDeviceAndSettingsTabsOnly() {
        compose.onNodeWithTag("main-tab-Devices").assertIsDisplayed()
        assertRemovedTabsAreAbsent()

        compose.onNodeWithTag("main-tab-Settings").performTouchInput { click() }
        compose.onNodeWithText("主题").assertIsDisplayed()
        assertRemovedTabsAreAbsent()
    }

    private fun assertRemovedTabsAreAbsent() {
        for (label in listOf("终端", "文件")) {
            compose.onAllNodes(
                hasText(label) or hasContentDescription(label),
                useUnmergedTree = true,
            ).assertCountEquals(0)
        }
    }
}
