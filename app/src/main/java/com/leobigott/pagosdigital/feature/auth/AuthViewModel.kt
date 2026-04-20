package com.leobigott.pagosdigital.feature.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leobigott.pagosdigital.core.storage.SessionStorage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val sessionStorage: SessionStorage
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionStorage.authTokenFlow.collect { token ->
                _authState.value = if (token.isNullOrBlank()) {
                    AuthState.Unauthenticated
                } else {
                    AuthState.Authenticated(token)
                }
            }
        }
    }

    fun login(email: String, password: String) {
        // Replace this with a real API call later.
        viewModelScope.launch {
            if (email.isNotBlank() && password.isNotBlank()) {
                sessionStorage.saveToken("demo-token")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionStorage.clearToken()
        }
    }
}
