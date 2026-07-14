package com.example.onechat.data.model

class Room (
    val roomId: String,
    val createdBy: String,
    val messagesList: List<Message>
)