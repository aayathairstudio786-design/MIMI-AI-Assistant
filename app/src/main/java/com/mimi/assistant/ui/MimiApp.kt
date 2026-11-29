package com.mimi.assistant.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mimi.assistant.ui.navigation.MimiDestination
import com.mimi.assistant.ui.screens.AppsScreen
import com.mimi.assistant.ui.screens.ChatScreen
import com.mimi.assistant.ui.screens.HomeScreen
import com.mimi.assistant.ui.screens.SettingsScreen
import com.mimi.assistant.ui.screens.TasksScreen
import com.mimi.assistant.ui.theme.NeonBlue
import com.mimi.assistant.ui.theme.Panel
import com.mimi.assistant.ui.theme.PanelRaised
import com.mimi.assistant.ui.theme.TextMuted
import com.mimi.assistant.ui.theme.Void

@Composable
fun MimiApp(vm: MainViewModel = viewModel()) {
    val ui by vm.state.collectAsStateWithLifecycle()
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route

    Scaffold(
        containerColor = Void,
        bottomBar = {
            NavigationBar(containerColor = Panel) {
                MimiDestination.entries.forEach { dest ->
                    NavigationBarItem(
                        selected = currentRoute == dest.route,
                        onClick = {
                            nav.navigate(dest.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label = { Text(dest.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NeonBlue,
                            selectedTextColor = NeonBlue,
                            indicatorColor = PanelRaised,
                            unselectedIconColor = TextMuted,
                            unselectedTextColor = TextMuted
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = MimiDestination.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(MimiDestination.Home.route) {
                HomeScreen(ui, onSend = vm::send, onMic = vm::toggleMic)
            }
            composable(MimiDestination.Chat.route) {
                ChatScreen(ui, onSend = vm::send, onMic = vm::toggleMic)
            }
            composable(MimiDestination.Tasks.route) { TasksScreen() }
            composable(MimiDestination.Apps.route) { AppsScreen() }
            composable(MimiDestination.Settings.route) { SettingsScreen() }
        }
    }
}
