package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.WorkstationCard
import com.example.ui.components.WorkstationScreenContainer

@Composable
fun UsernameResearchScreen(modifier: Modifier = Modifier) {
  WorkstationScreenContainer(modifier = modifier.testTag("screen_username_research")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.ManageSearch,
      title = stringResource(R.string.username_intro_title),
      description = stringResource(R.string.username_intro_body),
    )

    WorkstationCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.VerifiedUser,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = stringResource(R.string.username_self_audit_title),
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }
      Text(
        text = stringResource(R.string.username_self_audit_body),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    EmptyStatePanel(
      icon = Icons.Outlined.ManageSearch,
      title = stringResource(R.string.username_empty_title),
      message = stringResource(R.string.username_empty_body),
    )
  }
}
