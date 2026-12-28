package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.ui.components.OsintNavigationDrawerSheet
import com.example.ui.navigation.OsintDestination
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DigitalFootprintScreen
import com.example.ui.screens.DomainIntelligenceScreen
import com.example.ui.screens.InvestigationsScreen
import com.example.ui.screens.IpInformationScreen
import com.example.ui.screens.ReportsScreen
import com.example.ui.screens.SecurityResearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.UsernameResearchScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OsintWorkstationApp(modifier: Modifier = Modifier) {
  val navController = rememberNavController()
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  val context = LocalContext.current

  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = OsintDestination.fromRoute(backStackEntry?.destination?.route)

  fun navigateToDestination(destination: OsintDestination) {
    if (destination != currentDestination) {
      navController.navigate(destination.route) {
        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
      }
    }
  }

  fun showPlaceholderNotice(featureLabel: String) {
    scope.launch {
      snackbarHostState.currentSnackbarData?.dismiss()
      snackbarHostState.showSnackbar(
        message = context.getString(R.string.placeholder_action_notice, featureLabel),
        duration = SnackbarDuration.Short,
      )
    }
  }

  BackHandler(enabled = drawerState.isOpen) {
    scope.launch { drawerState.close() }
  }

  ModalNavigationDrawer(
    modifier = modifier.fillMaxSize(),
    drawerState = drawerState,
    drawerContent = {
      OsintNavigationDrawerSheet(
        currentDestination = currentDestination,
        onSelectDestination = { destination ->
          scope.launch { drawerState.close() }
          navigateToDestination(destination)
        },
      )
    },
  ) {
    Scaffold(
      modifier = Modifier.fillMaxSize(),
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets.safeDrawing,
      snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
          Snackbar(
            snackbarData = data,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            contentColor = MaterialTheme.colorScheme.onBackground,
            actionColor = MaterialTheme.colorScheme.secondary,
          )
        }
      },
      topBar = {
        Column {
          TopAppBar(
            title = {
              Text(
                text = stringResource(currentDestination.labelRes),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.testTag("top_bar_title"),
              )
            },
            navigationIcon = {
              IconButton(
                onClick = { scope.launch { drawerState.open() } },
                modifier = Modifier.testTag("drawer_menu_button"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Menu,
                  contentDescription = stringResource(R.string.cd_open_navigation_drawer),
                  tint = MaterialTheme.colorScheme.onBackground,
                )
              }
            },
            colors =
              TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onBackground,
                navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
              ),
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outline)
        }
      },
    ) { innerPadding ->
      NavHost(
        navController = navController,
        startDestination = OsintDestination.DASHBOARD.route,
        modifier = Modifier.fillMaxSize().padding(innerPadding),
      ) {
        composable(OsintDestination.DASHBOARD.route) {
          DashboardScreen(onNavigateTo = { navigateToDestination(it) })
        }
        composable(OsintDestination.INVESTIGATIONS.route) {
          InvestigationsScreen(onPlaceholderAction = ::showPlaceholderNotice)
        }
        composable(OsintDestination.DIGITAL_FOOTPRINT.route) {
          DigitalFootprintScreen(onPlaceholderAction = ::showPlaceholderNotice)
        }
        composable(OsintDestination.USERNAME_RESEARCH.route) {
          UsernameResearchScreen()
        }
        composable(OsintDestination.DOMAIN_INTELLIGENCE.route) {
          DomainIntelligenceScreen(onPlaceholderAction = ::showPlaceholderNotice)
        }
        composable(OsintDestination.IP_INFORMATION.route) {
          IpInformationScreen(onPlaceholderAction = ::showPlaceholderNotice)
        }
        composable(OsintDestination.SECURITY_RESEARCH.route) {
          SecurityResearchScreen()
        }
        composable(OsintDestination.REPORTS.route) {
          ReportsScreen(onPlaceholderAction = ::showPlaceholderNotice)
        }
        composable(OsintDestination.SETTINGS.route) {
          SettingsScreen()
        }
      }
    }
  }
}
