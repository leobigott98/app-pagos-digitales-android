package com.leobigott.pagosdigital.feature.payments.c2p

import com.leobigott.pagosdigital.core.network.ApiService
import javax.inject.Inject

class C2PRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun submitPayment(request: C2PRequest): C2PResponse {
        return apiService.createC2P(request)
    }
}
