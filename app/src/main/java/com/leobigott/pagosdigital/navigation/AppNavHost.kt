package com.leobigott.pagosdigital.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.leobigott.pagosdigital.feature.auth.AuthViewModel
import com.leobigott.pagosdigital.feature.auth.LoginScreen
import com.leobigott.pagosdigital.feature.home.HomeScreen
import com.leobigott.pagosdigital.feature.payments.c2p.C2PScreen
import kotlinx.coroutines.launch
import androidx.compose.ui.unit.dp

private data class BottomDestination(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun AppNavHost(startDestination: String) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(AppDestination.Login.route) {
            val authViewModel: AuthViewModel = hiltViewModel()
            LoginScreen(onLogin = authViewModel::login)
        }
        composable(AppDestination.Main.route) {
            MainShell(navController = navController)
        }
        composable(AppDestination.C2P.route) {
            C2PScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainShell(navController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val innerNavController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()

    val bottomItems = listOf(
        BottomDestination("home", "Inicio", Icons.Default.Home),
        BottomDestination("profile", "Perfil", Icons.Default.Person),
        BottomDestination("transactions", "Historial", Icons.Default.History),
        BottomDestination("analytics", "Análisis", Icons.Default.Analytics),
        BottomDestination("settings", "Configuración", Icons.Default.Settings),
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Cafetería El Buen Sabor", modifier = Modifier.padding(16.dp))
                Text("Ana Pérez · Cajero", modifier = Modifier.padding(horizontal = 16.dp))
                NavigationDrawerItem(
                    label = { Text("Recibos") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text("Ayuda y soporte") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text("Notificaciones") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) },
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    onClick = { authViewModel.logout() }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Terminal de Pago") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = null)
                        }
                    },
                    actions = {
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Notifications, contentDescription = null)
                        }
                    }
                )
            },
            bottomBar = {
                val navBackStackEntry = innerNavController.currentBackStackEntryAsState().value
                val currentRoute = navBackStackEntry?.destination?.route

                NavigationBar {
                    bottomItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                innerNavController.navigate(item.route) {
                                    popUpTo(innerNavController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = innerNavController,
                startDestination = "home",
                modifier = Modifier.padding(innerPadding)
            ) {
                composable("home") {
                    HomeScreen(onPaymentMethodClick = { route ->
                        if (route == "c2p") navController.navigate(AppDestination.C2P.route)
                    })
                }
                composable("profile") { Text("Pantalla de perfil") }
                composable("transactions") { Text("Pantalla de transacciones") }
                composable("analytics") { Text("Pantalla de análisis") }
                composable("settings") { Text("Pantalla de configuración") }
            }
        }
    }
}
