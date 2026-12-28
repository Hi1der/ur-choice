package com.example.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.WorkstationScreenContainer

@Composable
fun ReportsScreen(
  onPlaceholderAction: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val actionTitle = stringResource(R.string.reports_create_action)
  WorkstationScreenContainer(modifier = modifier.testTag("screen_reports")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.Assessment,
      title = stringResource(R.string.reports_intro_title),
      description = stringResource(R.string.reports_intro_body),
    )

    EmptyStatePanel(
      icon = Icons.Outlined.Assessment,
      title = stringResource(R.string.reports_empty_title),
      message = stringResource(R.string.reports_empty_body),
      actionLabel = actionTitle,
      actionTestTag = "create_report_placeholder_button",
      onActionClick = { onPlaceholderAction(actionTitle) },
    )
  }
}
