package com.example.onechat.data.remote

import android.annotation.SuppressLint
import android.util.Log
import com.example.onechat.data.model.Message
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import ua.naiksoftware.stomp.Stomp
import ua.naiksoftware.stomp.StompClient
import ua.naiksoftware.stomp.dto.LifecycleEvent

class StompManager{

    private var stompClient: StompClient? = null
    private val URL = "ws://10.0.2.2:8080/chat-ws"

    private val _incomingMessages = MutableSharedFlow<Message>()
    val incomingMessages = _incomingMessages.asSharedFlow()

    @SuppressLint("CheckResult")
    fun connect(roomId: String){

        stompClient = Stomp.over(
            Stomp.ConnectionProvider.OKHTTP,
            URL
        )

        stompClient!!.lifecycle()
            .subscribe { event ->

                when (event.type) {

                    LifecycleEvent.Type.OPENED -> {
                        log("STOMP Connected")

                        // Safe to subscribe NOW
                        subscribe(roomId)
                    }

                    LifecycleEvent.Type.CLOSED -> {
                        log("Connection Closed")
                    }

                    LifecycleEvent.Type.ERROR -> {
                        log(event.exception?.message ?: "Unknown Error")
                    }

                    LifecycleEvent.Type.FAILED_SERVER_HEARTBEAT -> {
                        log("Heartbeat Failed")
                    }
                }
            }

        stompClient!!.connect()
    }

    fun disconnect(){
        try {
            stompClient?.disconnect()
            log("Stomp Client DisConnected !!")
        } catch (e: Exception) {
            log(e.message.toString())
        }
    }

    fun log(msg: String){
        Log.d("stomp", msg)
    }

    @SuppressLint("CheckResult")
    fun subscribe(roomId: String){
        stompClient
            ?.topic("/topic/room/$roomId")
            ?.subscribe { topicMeessage->

                val message = Gson().fromJson(
                    topicMeessage.payload,
                    Message::class.java
                )
                CoroutineScope(Dispatchers.IO).launch {
                    _incomingMessages.emit(message)
                }
            }
    }

    fun sendMessage(roomId: String, json: String){
        stompClient
            ?.send("/app/sendMessage/$roomId", json)
            ?.subscribe()
    }

}