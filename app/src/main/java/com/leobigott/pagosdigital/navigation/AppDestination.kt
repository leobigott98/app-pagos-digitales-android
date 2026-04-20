package com.leobigott.pagosdigital.navigation

sealed class AppDestination(val route: String) {
    data object Login : AppDestination("login")
    data object Main : AppDestination("main")
    data object C2P : AppDestination("c2p")
}
