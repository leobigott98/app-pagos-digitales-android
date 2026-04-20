package com.leobigott.pagosdigital.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Nfc
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PhoneIphone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class PaymentMethodUi(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
fun HomeScreen(onPaymentMethodClick: (String) -> Unit) {
    val items = listOf(
        PaymentMethodUi("c2p", "Pago Móvil C2P", "Cobro a Persona", Icons.Default.PhoneAndroid),
        PaymentMethodUi("p2p", "Validar Pago Móvil", "Pago Móvil P2C", Icons.Default.PhoneIphone),
        PaymentMethodUi("qr", "Pago Móvil QR", "Código QR", Icons.Default.QrCode2),
        PaymentMethodUi("vuelto", "Pago Móvil Vuelto", "Transacción de Vuelto", Icons.Default.SwapHoriz),
        PaymentMethodUi("debin", "Débito Inmediato", "Tarjeta de Débito", Icons.Default.CreditCard),
        PaymentMethodUi("nfc", "NFC", "Pago sin Contacto", Icons.Default.Nfc),
        PaymentMethodUi("paypal", "PayPal", "Cuenta PayPal", Icons.Default.Payments),
        PaymentMethodUi("zelle", "Zelle", "Cuenta Zelle", Icons.Default.Bolt)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Seleccione un Método de Pago",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { item ->
                Card(onClick = { onPaymentMethodClick(item.route) }) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(item.icon, contentDescription = item.title)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.title,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = item.subtitle,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
