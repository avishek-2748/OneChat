package com.example.onechat.data.model.Dto

import kotlinx.serialization.Serializable

@Serializable
data class MessageRequest(
    val sender: String,
    val content: String,
    val roomId: String
)
