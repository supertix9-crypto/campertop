package com.example.campertop

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.campertop.ui.main.MainScreen
import com.example.campertop.ui.main.MaintenanceScreen
import com.example.campertop.ui.main.ChecklistScreen
import com.example.campertop.ui.main.PackingListScreen
import com.example.campertop.ui.main.NotificationsScreen

@Composable
fun MainNavigation() {
  val backStack = rememberNavBackStack(Main)

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider =
      entryProvider {
        entry<Main> {
          MainScreen(onItemClick = { navKey -> backStack.add(navKey) }, modifier = Modifier.safeDrawingPadding())
        }
        entry<Maintenance> { MaintenanceScreen(onBack = { backStack.removeLastOrNull() }) }
        entry<Checklist> { ChecklistScreen(onBack = { backStack.removeLastOrNull() }) }
        entry<PackingList> { PackingListScreen(onBack = { backStack.removeLastOrNull() }) }
        entry<Notifications> { NotificationsScreen(onBack = { backStack.removeLastOrNull() }) }
      },
  )
}
