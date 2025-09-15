package suvro.gfz.tuitionSync.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun DashboardScreen(navController: NavHostController) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Dashboard", style = MaterialTheme.typography.headlineMedium)
            MenuCard("Profile") { navController.navigate("profile") }
            MenuCard("Calendar") { navController.navigate("calendar") }
            MenuCard("Tuitions") { navController.navigate("tuitions") }
            MenuCard("Settings") { navController.navigate("settings") }
        }
    }
}
