package com.mimi.assistant.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

enum class MimiDestination(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Home", Icons.Default.Home),
    Chat("chat", "Chat", Icons.Default.MailOutline),
    Tasks("tasks", "Tasks", Icons.Default.CheckCircle),
    Apps("apps", "Apps", Icons.Default.Menu),
    Settings("settings", "Settings", Icons.Default.Settings)
}
