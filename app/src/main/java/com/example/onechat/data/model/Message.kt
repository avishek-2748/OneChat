package com.example.onechat.data.model

import kotlinx.serialization.Serializable
import java.time.LocalDateTime

@Serializable
data class Message(
    val sender: String,
    val content: String,
    val roomId: String,
    val timeStamp: String = "",
) {
    companion object {
        fun serializer() {
            TODO("Not yet implemented")
        }
    }
}