package com.leobigott.pagosdigital.core.network

import com.leobigott.pagosdigital.feature.payments.c2p.C2PRequest
import com.leobigott.pagosdigital.feature.payments.c2p.C2PResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/v0/cobros/c2p")
    suspend fun createC2P(@Body request: C2PRequest): C2PResponse
}
