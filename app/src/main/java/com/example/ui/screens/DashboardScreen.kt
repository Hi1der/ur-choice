package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.TravelExplore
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
import com.example.ui.components.QuickAccessTile
import com.example.ui.components.SectionLabel
import com.example.ui.components.StatSummaryCard
import com.example.ui.components.StatusBadge
import com.example.ui.components.WorkstationCard
import com.example.ui.components.WorkstationScreenContainer
import com.example.ui.navigation.OsintDestination

@Composable
fun DashboardScreen(
  onNavigateTo: (OsintDestination) -> Unit,
  modifier: Modifier = Modifier,
) {
  WorkstationScreenContainer(modifier = modifier.testTag("screen_dashboard")) {
    WorkstationCard(containerColor = MaterialTheme.colorScheme.surface) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.dashboard_welcome_eyebrow),
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.secondary,
        )
        StatusBadge(text = stringResource(R.string.badge_foundation_module))
      }
      Text(
        text = stringResource(R.string.dashboard_welcome_title),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
      )
      Text(
        text = stringResource(R.string.dashboard_welcome_subtitle),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    SectionLabel(text = stringResource(R.string.dashboard_stats_heading))
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        StatSummaryCard(
          label = stringResource(R.string.dashboard_stat_investigations),
          value = "0",
          icon = Icons.Outlined.FolderOpen,
          modifier = Modifier.weight(1f),
        )
        StatSummaryCard(
          label = stringResource(R.string.dashboard_stat_footprints),
          value = "0",
          icon = Icons.Outlined.Fingerprint,
          modifier = Modifier.weight(1f),
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        StatSummaryCard(
          label = stringResource(R.string.dashboard_stat_lookups),
          value = "0",
          icon = Icons.Outlined.TravelExplore,
          modifier = Modifier.weight(1f),
        )
        StatSummaryCard(
          label = stringResource(R.string.dashboard_stat_reports),
          value = "0",
          icon = Icons.Outlined.Assessment,
          modifier = Modifier.weight(1f),
        )
      }
    }

    SectionLabel(text = stringResource(R.string.dashboard_quick_access_heading))
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      QuickAccessTile(
        icon = Icons.Outlined.FolderOpen,
        title = stringResource(R.string.nav_investigations),
        subtitle = stringResource(R.string.dashboard_quick_investigations_desc),
        onClick = { onNavigateTo(OsintDestination.INVESTIGATIONS) },
        modifier = Modifier.testTag("quick_access_investigations"),
      )
      QuickAccessTile(
        icon = Icons.Outlined.Language,
        title = stringResource(R.string.nav_domain_intelligence),
        subtitle = stringResource(R.string.dashboard_quick_domain_desc),
        onClick = { onNavigateTo(OsintDestination.DOMAIN_INTELLIGENCE) },
        modifier = Modifier.testTag("quick_access_domain"),
      )
      QuickAccessTile(
        icon = Icons.Outlined.Router,
        title = stringResource(R.string.nav_ip_information),
        subtitle = stringResource(R.string.dashboard_quick_ip_desc),
        onClick = { onNavigateTo(OsintDestination.IP_INFORMATION) },
        modifier = Modifier.testTag("quick_access_ip"),
      )
      QuickAccessTile(
        icon = Icons.Outlined.ManageSearch,
        title = stringResource(R.string.nav_username_research),
        subtitle = stringResource(R.string.dashboard_quick_username_desc),
        onClick = { onNavigateTo(OsintDestination.USERNAME_RESEARCH) },
        modifier = Modifier.testTag("quick_access_username"),
      )
    }

    SectionLabel(text = stringResource(R.string.dashboard_recent_activity_heading))
    EmptyStatePanel(
      icon = Icons.Outlined.History,
      title = stringResource(R.string.dashboard_recent_activity_empty_title),
      message = stringResource(R.string.dashboard_recent_activity_empty_body),
    )

    SectionLabel(text = stringResource(R.string.dashboard_getting_started_heading))
    WorkstationCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.Info,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.secondary,
        )
        Text(
          text = stringResource(R.string.dashboard_getting_started_heading),
          style = MaterialTheme.typography.titleSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
      }
      Text(
        text = stringResource(R.string.dashboard_getting_started_body),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
