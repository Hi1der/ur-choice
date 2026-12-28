package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.Radar
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.SectionLabel
import com.example.ui.components.StatusBadge
import com.example.ui.components.WorkstationCard
import com.example.ui.components.WorkstationScreenContainer

private data class ResearchCategory(
  val titleRes: Int,
  val descRes: Int,
  val icon: ImageVector,
)

private val EducationalCategories =
  listOf(
    ResearchCategory(
      titleRes = R.string.research_cat_recon_title,
      descRes = R.string.research_cat_recon_desc,
      icon = Icons.Outlined.Radar,
    ),
    ResearchCategory(
      titleRes = R.string.research_cat_infra_title,
      descRes = R.string.research_cat_infra_desc,
      icon = Icons.Outlined.Hub,
    ),
    ResearchCategory(
      titleRes = R.string.research_cat_identity_title,
      descRes = R.string.research_cat_identity_desc,
      icon = Icons.Outlined.Policy,
    ),
    ResearchCategory(
      titleRes = R.string.research_cat_verification_title,
      descRes = R.string.research_cat_verification_desc,
      icon = Icons.Outlined.FactCheck,
    ),
  )

@Composable
fun SecurityResearchScreen(modifier: Modifier = Modifier) {
  WorkstationScreenContainer(modifier = modifier.testTag("screen_security_research")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.Security,
      title = stringResource(R.string.research_intro_title),
      description = stringResource(R.string.research_intro_body),
    )

    SectionLabel(text = stringResource(R.string.research_categories_heading))
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      EducationalCategories.forEach { category ->
        WorkstationCard {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.weight(1f),
            ) {
              Icon(
                imageVector = category.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
              )
              Text(
                text = stringResource(category.titleRes),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground,
              )
            }
            StatusBadge(text = stringResource(R.string.badge_placeholder))
          }
          Text(
            text = stringResource(category.descRes),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }

    EmptyStatePanel(
      icon = Icons.Outlined.LibraryBooks,
      title = stringResource(R.string.research_empty_title),
      message = stringResource(R.string.research_empty_body),
    )
  }
}
