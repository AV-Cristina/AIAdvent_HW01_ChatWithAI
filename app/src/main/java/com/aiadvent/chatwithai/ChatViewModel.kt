package com.aiadvent.chatwithai

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aiadvent.chatwithai.data.repository.ChatRepository
import kotlinx.coroutines.launch
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()

    private val _response = MutableLiveData<String>()
    val response: LiveData<String> = _response

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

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
