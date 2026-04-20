package com.leobigott.pagosdigital.feature.payments.c2p

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class C2PRequest(
    @SerialName("telefono") val phone: String,
    @SerialName("banco") val bank: String,
    @SerialName("monto") val amount: String,
    @SerialName("motivo") val reason: String,
    @SerialName("token") val otp: String,
    @SerialName("idPersona") val idNumber: String
)

@Serializable
data class C2PResponse(
    val ok: Boolean = true,
    val message: String? = null,
    val body: C2PResponseBody? = null
)

@Serializable
data class C2PResponseBody(
    val referencia: String? = null,
    val codigoReverso: String? = null
)

data class C2PFormState(
    val amount: String = "",
    val reason: String = "",
    val phone: String = "",
    val bank: String = "",
    val idNumber: String = "",
    val otp: String = ""
)
