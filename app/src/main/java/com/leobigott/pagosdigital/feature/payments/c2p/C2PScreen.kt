package com.leobigott.pagosdigital.feature.payments.c2p

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun C2PScreen(
    viewModel: C2PViewModel = hiltViewModel()
) {
    val formState by viewModel.formState.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text("Nuevo Pago C2P", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = formState.amount,
                onValueChange = viewModel::updateAmount,
                label = { Text("Monto") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.reason,
                onValueChange = viewModel::updateReason,
                label = { Text("Motivo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.phone,
                onValueChange = viewModel::updatePhone,
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.bank,
                onValueChange = viewModel::updateBank,
                label = { Text("Banco") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.idNumber,
                onValueChange = viewModel::updateIdNumber,
                label = { Text("Cédula / RIF") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = formState.otp,
                onValueChange = viewModel::updateOtp,
                label = { Text("OTP") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = viewModel::submit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cobrar")
            }
        }
    }

    when (val state = uiState) {
        C2PUiState.Idle -> Unit
        C2PUiState.Loading -> {
            AlertDialog(
                onDismissRequest = {},
                confirmButton = {},
                title = { Text("Procesando") },
                text = { CircularProgressIndicator() }
            )
        }
        is C2PUiState.Success -> {
            AlertDialog(
                onDismissRequest = viewModel::resetMessage,
                confirmButton = {
                    TextButton(onClick = viewModel::resetMessage) {
                        Text("Cerrar")
                    }
                },
                title = { Text("Pago procesado exitosamente") },
                text = {
                    Text(
                        "Referencia: ${state.response.body?.referencia ?: "N/A"}\n" +
                            "Código reverso: ${state.response.body?.codigoReverso ?: "N/A"}"
                    )
                }
            )
        }
        is C2PUiState.Error -> {
            AlertDialog(
                onDismissRequest = viewModel::resetMessage,
                confirmButton = {
                    TextButton(onClick = viewModel::resetMessage) {
                        Text("Cerrar")
                    }
                },
                title = { Text("Error") },
                text = { Text(state.message) }
            )
        }
    }
}
