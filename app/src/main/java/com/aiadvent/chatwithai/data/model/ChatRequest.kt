package com.aiadvent.chatwithai.data.model

data class ChatRequest(
    val model: String = "gpt-4o-mini",
    val messages: List<Message>,
    val max_tokens: Int = 200
)

data class Message(
    val role: String,
    val content: String
)