package com.example.onechat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.onechat.ui.Home.HomeScreen
import com.example.onechat.ui.Home.HomeViewModel
import com.example.onechat.ui.Screens
import com.example.onechat.ui.chat.ChatScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Home
    ) {
        composable<Screens.Home>{
            val viewModel: HomeViewModel = hiltViewModel()

            HomeScreen(
                onJoinRoomClick = {roomId, userName ->
                    viewModel.joinChatRoom(
                        roomId = roomId,
                        userName = userName,
                        onJoinSuccess = {
                            navController.navigate(
                                Screens.Chat(
                                    roomId = roomId,
                                    userName = userName
                                )
                            )
                        }
                    )
                },
                onCreateRoomClick = { roomId, userName->
                    viewModel.createRoom(roomId = roomId, userName = userName)
                }
            )
        }
        composable<Screens.Chat>{backStackEntry->

            val chatArgs = backStackEntry.toRoute<Screens.Chat>()
            ChatScreen(
                roomId = chatArgs.roomId,
                userName = chatArgs.userName,
                onBackClick = {navController.popBackStack()}
            )
        }
    }
}