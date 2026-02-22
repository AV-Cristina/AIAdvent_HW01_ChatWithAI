package com.aiadvent.chatwithai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aiadvent.chatwithai.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()

    private val _response = MutableStateFlow("")
    val response: StateFlow<String> = _response

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun sendQuestion(question: String) {

        _loading.value = true

        viewModelScope.launch {
            try {
                val result = repository.askQuestion(question)
                _response.value = result
            } catch (e: Exception) {
                _response.value = "Error: ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }
}