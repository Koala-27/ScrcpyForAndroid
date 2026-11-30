package io.github.miuzarte.scrcpyforandroid

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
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
        compose.onNode(hasClickAction() and hasText("设备")).assertIsDisplayed()
        compose.onNodeWithText("终端").assertDoesNotExist()
        compose.onNodeWithText("文件").assertDoesNotExist()

        compose.onNode(hasClickAction() and hasText("设置")).performClick()
        compose.onNodeWithText("主题").assertIsDisplayed()
        compose.onNodeWithText("终端").assertDoesNotExist()
        compose.onNodeWithText("文件").assertDoesNotExist()
    }
}
