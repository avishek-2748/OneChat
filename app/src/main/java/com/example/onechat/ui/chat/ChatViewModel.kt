package com.example.onechat.ui.chat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.onechat.data.model.Dto.MessageRequest
import com.example.onechat.data.repository.ChatRepository
import com.example.onechat.ui.event.ChatEvent
import com.example.onechat.ui.state.ChatUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository
) : ViewModel() {
    private val _chatUiState = MutableStateFlow(ChatUiState())
    val chatUiState = _chatUiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.incomingMessage.collect { message ->
                _chatUiState.update {
                    it.copy(
                        messages = it.messages + message
                    )
                }
            }
        }
    }

    fun onEvent(event: ChatEvent) {
        when (event) {
            is ChatEvent.disconnect -> {
                repository.disconnect()
            }

            is ChatEvent.sendMessages -> {
                sendMessage(
                    sender = event.sender, content = event.content, roomId = event.roomId
                )

            }

            is ChatEvent.EnterRoom -> {
                loadChatHistory(event.roomId)
                repository.connect(event.roomId)
            }

            else -> {}
        }
    }

    private fun sendMessage(
        sender: String, content: String, roomId: String
    ) {
        val request = MessageRequest(
            sender, content, roomId
        )

        repository.senMessage(request)

    }

    private fun loadChatHistory(roomId: String) {
        viewModelScope.launch {
            try {
                val response = repository.getMessagesHistory(roomId)
                if (response.isSuccessful) {
                    _chatUiState.update {
                        it.copy(
                            messages = response.body() ?: emptyList()
                        )
                    }
                } else {
                    Log.d("Stomp", "Server Error")
                }
            } catch (e: Exception) {
                Log.d("Stomp", e.message.toString())
            }
        }
    }
}