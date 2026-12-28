package com.example.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.WorkstationScreenContainer

@Composable
fun InvestigationsScreen(
  onPlaceholderAction: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val actionTitle = stringResource(R.string.investigations_create_action)
  WorkstationScreenContainer(modifier = modifier.testTag("screen_investigations")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.FolderOpen,
      title = stringResource(R.string.investigations_intro_title),
      description = stringResource(R.string.investigations_intro_body),
    )

    EmptyStatePanel(
      icon = Icons.Outlined.FolderOpen,
      title = stringResource(R.string.investigations_empty_title),
      message = stringResource(R.string.investigations_empty_body),
      actionLabel = actionTitle,
      actionTestTag = "create_investigation_placeholder_button",
      onActionClick = { onPlaceholderAction(actionTitle) },
    )
  }
}
