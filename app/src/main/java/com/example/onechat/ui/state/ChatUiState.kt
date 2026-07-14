package com.example.onechat.ui.state

import com.example.onechat.data.model.Message

data class ChatUiState(
    val messages: List<Message> = emptyList(),
    val isLoading: Boolean = false,
    val isError: Boolean = false,
)
