package com.example.onechat.ui

import kotlinx.serialization.Serializable

sealed interface Screens{

    @Serializable
    object Home: Screens

    @Serializable
    data class Chat(
        val roomId: String,
        val userName: String
    ): Screens
}