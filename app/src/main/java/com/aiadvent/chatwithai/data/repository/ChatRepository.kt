package com.aiadvent.chatwithai.data.repository

import com.aiadvent.chatwithai.data.model.ChatRequest
import com.aiadvent.chatwithai.data.model.Message
import com.aiadvent.chatwithai.data.network.RetrofitClient

class ChatRepository {

    // Храним историю диалога
    private val chatHistory = mutableListOf<Message>()

    suspend fun askQuestion(question: String): String {

        // Добавляем system prompt (только один раз)
        if (chatHistory.isEmpty()) {
            chatHistory.add(
                Message(
                    "system",
                    "Ты помощник. Отвечай кратко и понятно."
                )
            )
        }

        // Добавляем сообщение пользователя
        chatHistory.add(Message("user", question))

        // Ограничиваем историю (последние 4 сообщения + system)
        val trimmedHistory = if (chatHistory.size > 5) {
            listOf(chatHistory.first()) + chatHistory.takeLast(4)
        } else {
            chatHistory
        }

        val request = ChatRequest(
            messages = trimmedHistory,
            max_tokens = 200
        )

        val response = RetrofitClient.api.sendMessage(request)

        if (response.isSuccessful) {

            val answer = response.body()
                ?.choices
                ?.first()
                ?.message
                ?.content ?: "Empty response"

            // Добавляем ответ модели в историю
            chatHistory.add(Message("assistant", answer))

            return answer

        } else {
            return "Error: ${response.code()}"
        }
    }
}
