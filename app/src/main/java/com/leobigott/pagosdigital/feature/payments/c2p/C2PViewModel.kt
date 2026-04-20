package com.leobigott.pagosdigital.feature.payments.c2p

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface C2PUiState {
    data object Idle : C2PUiState
    data object Loading : C2PUiState
    data class Success(val response: C2PResponse) : C2PUiState
    data class Error(val message: String) : C2PUiState
}

@HiltViewModel
class C2PViewModel @Inject constructor(
    private val repository: C2PRepository
) : ViewModel() {

    private val _formState = MutableStateFlow(C2PFormState())
    val formState: StateFlow<C2PFormState> = _formState.asStateFlow()

    private val _uiState = MutableStateFlow<C2PUiState>(C2PUiState.Idle)
    val uiState: StateFlow<C2PUiState> = _uiState.asStateFlow()

    fun updateAmount(value: String) = _formState.value.let { _formState.value = it.copy(amount = value) }
    fun updateReason(value: String) = _formState.value.let { _formState.value = it.copy(reason = value) }
    fun updatePhone(value: String) = _formState.value.let { _formState.value = it.copy(phone = value) }
    fun updateBank(value: String) = _formState.value.let { _formState.value = it.copy(bank = value) }
    fun updateIdNumber(value: String) = _formState.value.let { _formState.value = it.copy(idNumber = value) }
    fun updateOtp(value: String) = _formState.value.let { _formState.value = it.copy(otp = value) }

    fun submit() {
        val form = _formState.value
        if (form.amount.isBlank() || form.phone.isBlank() || form.bank.isBlank() || form.idNumber.isBlank() || form.otp.isBlank()) {
            _uiState.value = C2PUiState.Error("Complete todos los campos obligatorios.")
            return
        }

        viewModelScope.launch {
            _uiState.value = C2PUiState.Loading
            runCatching {
                repository.submitPayment(
                    C2PRequest(
                        phone = form.phone,
                        bank = form.bank,
                        amount = form.amount,
                        reason = form.reason,
                        otp = form.otp,
                        idNumber = form.idNumber
                    )
                )
            }.onSuccess { response ->
                _uiState.value = C2PUiState.Success(response)
            }.onFailure { error ->
                _uiState.value = C2PUiState.Error(error.message ?: "Ocurrió un error inesperado.")
            }
        }
    }

    fun resetMessage() {
        _uiState.value = C2PUiState.Idle
    }
}
