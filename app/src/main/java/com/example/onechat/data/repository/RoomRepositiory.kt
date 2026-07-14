package com.example.onechat.data.repository

import com.example.onechat.data.model.Dto.CreateRoomRequest
import com.example.onechat.data.model.Message
import com.example.onechat.data.model.Room
import com.example.onechat.data.remote.RoomApi
import retrofit2.Response
import javax.inject.Inject

class RoomRepositiory @Inject constructor(
    private val api: RoomApi
) {
    suspend fun createRoom(roomId: String, userName: String): Response<Room>{
        return api.createRoom(CreateRoomRequest(roomId, userName))
    }

    suspend fun joinRoom(roomId: String): Response<Room>{
        return api.joinRoom(roomId)
    }
}