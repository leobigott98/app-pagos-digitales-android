package com.leobigott.pagosdigital.feature.auth

sealed interface AuthState {
    data object Loading : AuthState
    data object Unauthenticated : AuthState
    data class Authenticated(val token: String) : AuthState
}
