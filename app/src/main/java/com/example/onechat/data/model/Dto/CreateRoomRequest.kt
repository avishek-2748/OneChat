package com.example.onechat.data.model.Dto

import kotlinx.serialization.Serializable


@Serializable
data class CreateRoomRequest(
    val roomId: String,
    val userName: String
)
