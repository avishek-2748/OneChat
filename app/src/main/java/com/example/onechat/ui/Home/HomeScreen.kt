package com.example.onechat.ui.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onechat.R
import com.example.onechat.ui.theme.buttonBlue
import com.example.onechat.ui.theme.buttonGreen
import com.example.onechat.ui.theme.homeDarkBackground
import com.example.onechat.ui.theme.homeDarkCardColor

@Composable
fun HomeScreen(
    onJoinRoomClick: (roomId: String, userName: String) -> Unit,
    onCreateRoomClick: (roomId: String, userName: String) -> Unit
) {
    var userName by remember { mutableStateOf("") }
    var roomId by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(homeDarkBackground)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.img),
                contentDescription = null,
                modifier = Modifier
                    .padding(24.dp)
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = homeDarkCardColor)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    //Header text
                    Text(
                        text = "Join/Create Room",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(bottom = 16.dp)
                    )
                    // Input Section
                    Text(
                        text = "Your Name",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    HomeTextField(
                        isSinngle = true,
                        value = userName,
                        placeholdertext = "Enter Your Name",
                        onValueChange = { userName = it },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text, imeAction = ImeAction.Next
                        ),
                        keyboardAction = KeyboardActions(
                            onNext = {
                                focusManager.moveFocus(FocusDirection.Down)
                            })
                    )
                    Text(
                        text = "Room ID",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    HomeTextField(
                        isSinngle = true,
                        value = roomId,
                        placeholdertext = "Enter Room ID",
                        onValueChange = { roomId = it },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number, imeAction = ImeAction.Done
                        ),
                        keyboardAction = KeyboardActions(
                            onNext = {
                                focusManager.moveFocus(FocusDirection.Exit)
                            })
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        OnHomeButton(
                            color = buttonGreen, text = "Join Room", onClick = {onJoinRoomClick(roomId, userName)})
                        OnHomeButton(
                            color = buttonBlue, text = "Create Room", onClick = {onCreateRoomClick(roomId, userName)})
                    }
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun homeScreenPreview() {
    HomeScreen(onJoinRoomClick = { name, roomId ->
    }, onCreateRoomClick = { name, roomId ->
    })
}