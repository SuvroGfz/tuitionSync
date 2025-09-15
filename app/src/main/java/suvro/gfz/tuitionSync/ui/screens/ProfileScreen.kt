package suvro.gfz.tuitionSync.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding

@Composable
fun ProfileScreen() {
    Scaffold { padding ->
        Text(
            "Profile Screen (student/tutor info)",
            Modifier.padding(padding).padding(16.dp)
        )
    }
}
