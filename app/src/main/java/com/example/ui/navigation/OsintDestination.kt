package com.example.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.ManageSearch
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

const val ROUTE_DASHBOARD = "dashboard"
const val ROUTE_INVESTIGATIONS = "investigations"
const val ROUTE_DIGITAL_FOOTPRINT = "digital_footprint"
const val ROUTE_USERNAME_RESEARCH = "username_research"
const val ROUTE_DOMAIN_INTELLIGENCE = "domain_intelligence"
const val ROUTE_IP_INFORMATION = "ip_information"
const val ROUTE_SECURITY_RESEARCH = "security_research"
const val ROUTE_REPORTS = "reports"
const val ROUTE_SETTINGS = "settings"

enum class DrawerSection(@StringRes val titleRes: Int) {
  OVERVIEW(R.string.drawer_section_overview),
  MODULES(R.string.drawer_section_modules),
  WORKSPACE(R.string.drawer_section_workspace),
}

enum class OsintDestination(
  val route: String,
  @StringRes val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val section: DrawerSection,
) {
  DASHBOARD(
    route = ROUTE_DASHBOARD,
    labelRes = R.string.nav_dashboard,
    selectedIcon = Icons.Filled.Dashboard,
    unselectedIcon = Icons.Outlined.Dashboard,
    section = DrawerSection.OVERVIEW,
  ),
  INVESTIGATIONS(
    route = ROUTE_INVESTIGATIONS,
    labelRes = R.string.nav_investigations,
    selectedIcon = Icons.Filled.Folder,
    unselectedIcon = Icons.Outlined.FolderOpen,
    section = DrawerSection.OVERVIEW,
  ),
  DIGITAL_FOOTPRINT(
    route = ROUTE_DIGITAL_FOOTPRINT,
    labelRes = R.string.nav_digital_footprint,
    selectedIcon = Icons.Filled.Fingerprint,
    unselectedIcon = Icons.Outlined.Fingerprint,
    section = DrawerSection.MODULES,
  ),
  USERNAME_RESEARCH(
    route = ROUTE_USERNAME_RESEARCH,
    labelRes = R.string.nav_username_research,
    selectedIcon = Icons.Filled.ManageSearch,
    unselectedIcon = Icons.Outlined.ManageSearch,
    section = DrawerSection.MODULES,
  ),
  DOMAIN_INTELLIGENCE(
    route = ROUTE_DOMAIN_INTELLIGENCE,
    labelRes = R.string.nav_domain_intelligence,
    selectedIcon = Icons.Filled.Language,
    unselectedIcon = Icons.Outlined.Language,
    section = DrawerSection.MODULES,
  ),
  IP_INFORMATION(
    route = ROUTE_IP_INFORMATION,
    labelRes = R.string.nav_ip_information,
    selectedIcon = Icons.Filled.Router,
    unselectedIcon = Icons.Outlined.Router,
    section = DrawerSection.MODULES,
  ),
  SECURITY_RESEARCH(
    route = ROUTE_SECURITY_RESEARCH,
    labelRes = R.string.nav_security_research,
    selectedIcon = Icons.Filled.Security,
    unselectedIcon = Icons.Outlined.Security,
    section = DrawerSection.MODULES,
  ),
  REPORTS(
    route = ROUTE_REPORTS,
    labelRes = R.string.nav_reports,
    selectedIcon = Icons.Filled.Assessment,
    unselectedIcon = Icons.Outlined.Assessment,
    section = DrawerSection.WORKSPACE,
  ),
  SETTINGS(
    route = ROUTE_SETTINGS,
    labelRes = R.string.nav_settings,
    selectedIcon = Icons.Filled.Settings,
    unselectedIcon = Icons.Outlined.Settings,
    section = DrawerSection.WORKSPACE,
  );

  companion object {
    fun fromRoute(route: String?): OsintDestination {
      return entries.firstOrNull { it.route == route } ?: DASHBOARD
    }
  }
}
