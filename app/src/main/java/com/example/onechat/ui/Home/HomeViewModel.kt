package com.example.onechat.ui.Home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.onechat.data.repository.RoomRepositiory
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch


@HiltViewModel
class HomeViewModel@Inject constructor(
    private val repository: RoomRepositiory
) : ViewModel() {

    fun createRoom(roomId: String, userName: String){
        viewModelScope.launch {
            try {
                val response = repository.createRoom(roomId, userName)
                if(response.isSuccessful){
                    val roomData = response.body()
                    Log.d("createRoom", roomData.toString())
                }else{
                    print(response.body())
                }
            }catch (e: Exception){
                print("Unknow Error!!")
            }
        }
    }

    fun joinChatRoom(roomId: String, userName: String, onJoinSuccess: ()-> Unit){
        viewModelScope.launch {
            try {
                val response = repository.joinRoom(roomId)
                if(response.isSuccessful && response.body() != null){
                    onJoinSuccess()
                    print("Room Joined Succesfully")
                }
                else{
                    print("Room Not Found")
                }
            }catch (e: Exception){
                print(e.message.toString())
            }
        }
    }
}