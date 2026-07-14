package com.example.onechat.data.remote

import com.example.onechat.data.model.Dto.CreateRoomRequest
import com.example.onechat.data.model.Message
import com.example.onechat.data.model.Room
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface RoomApi {

    @POST("api/v1/rooms")
    suspend fun createRoom(
       @Body request: CreateRoomRequest
    ): Response<Room>

    @GET("api/v1/rooms/{roomId}")
    suspend fun joinRoom(
        @Path("roomId") roomId: String
    ): Response<Room>

    @GET("api/v1/rooms/{roomId}/messages")
    suspend fun getMessages(
        @Path("roomId") roomId: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<List<Message>>

}