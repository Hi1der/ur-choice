package com.example.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.ModuleHeaderCard
import com.example.ui.components.WorkstationCard
import com.example.ui.components.WorkstationScreenContainer
import com.example.ui.theme.OsintMonoInputStyle

@Composable
fun DomainIntelligenceScreen(
  onPlaceholderAction: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  var domainQuery by rememberSaveable { mutableStateOf("") }
  val keyboardController = LocalSoftwareKeyboardController.current
  val lookupActionLabel = stringResource(R.string.domain_lookup_action)

  WorkstationScreenContainer(modifier = modifier.testTag("screen_domain_intelligence")) {
    ModuleHeaderCard(
      icon = Icons.Outlined.Language,
      title = stringResource(R.string.domain_intro_title),
      description = stringResource(R.string.domain_intro_body),
      badgeText = stringResource(R.string.badge_not_connected),
    )

    WorkstationCard {
      OutlinedTextField(
        value = domainQuery,
        onValueChange = { domainQuery = it },
        modifier = Modifier.fillMaxWidth().testTag("domain_input_field"),
        textStyle = OsintMonoInputStyle,
        label = { Text(text = stringResource(R.string.domain_input_label)) },
        placeholder = {
          Text(
            text = stringResource(R.string.domain_input_placeholder),
            style = OsintMonoInputStyle,
          )
        },
        supportingText = {
          Text(
            text = stringResource(R.string.domain_input_supporting),
            style = MaterialTheme.typography.bodySmall,
          )
        },
        trailingIcon = {
          if (domainQuery.isNotEmpty()) {
            IconButton(onClick = { domainQuery = "" }) {
              Icon(
                imageVector = Icons.Outlined.Clear,
                contentDescription = null,
              )
            }
          }
        },
        singleLine = true,
        keyboardOptions =
          KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Done),
        keyboardActions =
          KeyboardActions(
            onDone = {
              keyboardController?.hide()
              onPlaceholderAction(lookupActionLabel)
            }
          ),
        colors =
          OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedLabelColor = MaterialTheme.colorScheme.secondary,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedTextColor = MaterialTheme.colorScheme.onBackground,
            unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
            cursorColor = MaterialTheme.colorScheme.secondary,
          ),
      )

      Button(
        onClick = {
          keyboardController?.hide()
          onPlaceholderAction(lookupActionLabel)
        },
        modifier = Modifier.fillMaxWidth().testTag("domain_lookup_button"),
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      ) {
        Text(
          text = lookupActionLabel,
          style = MaterialTheme.typography.labelLarge,
        )
      }
    }

    EmptyStatePanel(
      icon = Icons.Outlined.Language,
      title = stringResource(R.string.domain_results_empty_title),
      message = stringResource(R.string.domain_results_empty_body),
    )
  }
}
