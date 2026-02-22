package com.aiadvent.chatwithai.data.network

import com.aiadvent.chatwithai.data.model.ChatRequest
import com.aiadvent.chatwithai.data.model.ChatResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface DeepSeekApi {

    @POST("chat/completions")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): Response<ChatResponse>
}