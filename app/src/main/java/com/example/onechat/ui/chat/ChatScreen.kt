package com.example.onechat.ui.chat

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.onechat.data.model.Dto.MessageRequest
import com.example.onechat.ui.event.ChatEvent
import com.example.onechat.ui.theme.homeDarkBackground
import com.google.gson.Gson

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "CoroutineCreationDuringComposition")
@Composable
fun ChatScreen(
    roomId: String,
    userName: String,
    onBackClick: () -> Unit,
    viewModel: ChatViewModel = hiltViewModel()
) {
    LaunchedEffect(roomId) {
        viewModel.onEvent(
            ChatEvent.EnterRoom(roomId)
        )
    }
    val state by viewModel.chatUiState.collectAsState()
    val listState = rememberLazyListState()
    var typedText by remember { mutableStateOf("") }

    LaunchedEffect(state.messages.size) {
        if (state.messages.isNotEmpty()) {
            listState.animateScrollToItem(state.messages.lastIndex)
        }
    }
    LaunchedEffect(listState) {
        snapshotFlow {
            listState.firstVisibleItemIndex
        }.collect { firstVisible ->
            if (firstVisible == 0) {
                viewModel.loadMoreMessages(roomId)
            }
        }
    }

    Scaffold(topBar = {
        ChatTopBar(
            roomId = roomId,
            usename = userName,
            onClick = {},
            onBackClick = { onBackClick },
            Modifier.shadow(12.dp, ambientColor = Color.Gray)
        )
    }, bottomBar = {
        ChatBottomBar(
            textValue = typedText,
            onValueChange = { typedText = it },
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding(),
            onFileClick = {},
            onSendClick = { content ->
                viewModel.onEvent(
                    ChatEvent.sendMessages(
                        sender = userName, content = content, roomId = roomId
                    )
                )
                typedText = ""
            })
    }) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = homeDarkBackground)
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                state = listState
            ) {
                items(
                    state.messages, key = { it.timeStamp }) { chat ->
                    MessageBox(
                        useName = chat.sender,
                        content = chat.content,
                        isMe = chat.sender == userName,
                        timeStamp = chat.timeStamp
                    )
                }
            }
        }
    }
    DisposableEffect(Unit) {
        onDispose {
            viewModel.onEvent(
                ChatEvent.disconnect
            )
        }
    }
}