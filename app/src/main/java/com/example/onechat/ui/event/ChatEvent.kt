package com.example.onechat.ui.event

sealed interface ChatEvent {

    data class EnterRoom(
        val roomId: String
    ): ChatEvent

    data class sendMessages(
        val sender: String,
        val content: String,
        val roomId: String
    ): ChatEvent

    data class newMessageAdded(
        val sender: String,
        val content: String,
        val roomId: String
    ): ChatEvent

    object disconnect: ChatEvent
}