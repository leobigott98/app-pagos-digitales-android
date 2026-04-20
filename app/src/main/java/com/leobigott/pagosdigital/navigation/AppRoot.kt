package com.leobigott.pagosdigital.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.leobigott.pagosdigital.feature.auth.AuthState
import com.leobigott.pagosdigital.feature.auth.AuthViewModel

@Composable
fun AppRoot(
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val authState by authViewModel.authState.collectAsStateWithLifecycle()

    when (authState) {
        AuthState.Loading -> Text("Cargando...")
        AuthState.Unauthenticated -> AppNavHost(startDestination = AppDestination.Login.route)
        is AuthState.Authenticated -> AppNavHost(startDestination = AppDestination.Main.route)
    }
}
