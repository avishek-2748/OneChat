package com.example.onechat.data.repository

import com.example.onechat.data.model.Dto.MessageRequest
import com.example.onechat.data.model.Message
import com.example.onechat.data.remote.RoomApi
import com.example.onechat.data.remote.StompManager
import com.google.gson.Gson
import retrofit2.Response
import javax.inject.Inject

class ChatRepository @Inject constructor(
    private val stompManager: StompManager, private val api: RoomApi
) {

    val incomingMessage = stompManager.incomingMessages

    fun connect(roomId: String) {
        stompManager.connect(roomId = roomId)
    }

    fun disconnect() {
        stompManager.disconnect()
    }

    fun senMessage(request: MessageRequest) {

        val json = Gson().toJson(request)

        stompManager.sendMessage(
            roomId = request.roomId, json = json
        )
    }

    suspend fun getMessagesHistory(roomId: String): Response<List<Message>> {
        return api.getMessages(roomId)
    }
}