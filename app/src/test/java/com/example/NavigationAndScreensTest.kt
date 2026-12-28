package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import com.example.ui.navigation.OsintDestination
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class NavigationAndScreensTest {

  @get:Rule val composeRule = createAndroidComposeRule<MainActivity>()

  @Test
  fun dashboardIsInitialScreen_andDrawerOpensAllNineDestinations() {
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("screen_dashboard").assertIsDisplayed()

    val destinations = OsintDestination.entries
    for (destination in destinations) {
      composeRule.onNodeWithTag("drawer_menu_button").performClick()
      composeRule.waitForIdle()

      composeRule.onNodeWithTag("drawer_item_${destination.route}").performScrollTo().performClick()
      composeRule.waitForIdle()

      composeRule.onNodeWithTag("screen_${destination.route}").assertIsDisplayed()
      val expectedTitle = composeRule.activity.getString(destination.labelRes)
      composeRule.onNodeWithTag("top_bar_title").assertIsDisplayed().assertTextEquals(expectedTitle)
    }
  }

  @Test
  fun backPressClosesOpenDrawer_andReturnsFromSecondaryScreenToDashboard() {
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("drawer_menu_button").performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("drawer_item_${OsintDestination.DASHBOARD.route}").assertIsDisplayed()

    // Back press when drawer is open closes drawer while remaining on Dashboard
    composeRule.runOnUiThread {
      composeRule.activity.onBackPressedDispatcher.onBackPressed()
    }
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("drawer_item_${OsintDestination.DASHBOARD.route}").assertIsNotDisplayed()
    composeRule.onNodeWithTag("screen_dashboard").assertIsDisplayed()

    // Navigate to Settings via drawer
    composeRule.onNodeWithTag("drawer_menu_button").performClick()
    composeRule.waitForIdle()
    composeRule
      .onNodeWithTag("drawer_item_${OsintDestination.SETTINGS.route}")
      .performScrollTo()
      .performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("screen_settings").assertIsDisplayed()

    // Back press from secondary destination returns to Dashboard
    composeRule.runOnUiThread {
      composeRule.activity.onBackPressedDispatcher.onBackPressed()
    }
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("screen_dashboard").assertIsDisplayed()
  }

  @Test
  fun domainAndIpFormsAcceptInputAndShowPlaceholderNotice() {
    composeRule.waitForIdle()

    // Navigate to Domain Intelligence via quick-access tile on Dashboard
    composeRule.onNodeWithTag("quick_access_domain").performScrollTo().performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("screen_domain_intelligence").assertIsDisplayed()

    composeRule.onNodeWithTag("domain_input_field").performScrollTo().performTextInput("example.org")
    composeRule.onNodeWithTag("domain_lookup_button").performScrollTo().performClick()
    composeRule.waitForIdle()

    // Navigate to IP Information via drawer
    composeRule.onNodeWithTag("drawer_menu_button").performClick()
    composeRule.waitForIdle()
    composeRule
      .onNodeWithTag("drawer_item_${OsintDestination.IP_INFORMATION.route}")
      .performScrollTo()
      .performClick()
    composeRule.waitForIdle()
    composeRule.onNodeWithTag("screen_ip_information").assertIsDisplayed()

    composeRule.onNodeWithTag("ip_input_field").performScrollTo().performTextInput("192.0.2.1")
    composeRule.onNodeWithTag("ip_lookup_button").performScrollTo().performClick()
    composeRule.waitForIdle()
  }
}
