package com.example.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.WorkstationScreenContainer

@Composable
fun DigitalFootprintScreen(
  onPlaceholderAction: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val actionTitle = stringResource(R.string.footprint_add_action)
  WorkstationScreenContainer(modifier = modifier.testTag("screen_digital_footprint")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.Fingerprint,
      title = stringResource(R.string.footprint_intro_title),
      description = stringResource(R.string.footprint_intro_body),
    )

    EmptyStatePanel(
      icon = Icons.Outlined.Fingerprint,
      title = stringResource(R.string.footprint_empty_title),
      message = stringResource(R.string.footprint_empty_body),
      actionLabel = actionTitle,
      actionTestTag = "add_footprint_placeholder_button",
      onActionClick = { onPlaceholderAction(actionTitle) },
    )
  }
}
