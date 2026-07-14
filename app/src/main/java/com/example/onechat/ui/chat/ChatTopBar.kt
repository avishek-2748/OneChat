package com.example.onechat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onechat.ui.theme.cardBackground

@Composable
fun ChatTopBar(
    roomId: String,
    usename: String,
    onClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .background(color = cardBackground)
            .padding(vertical = 8.dp)
    ) {
        Spacer(
            Modifier.width(24.dp)
        )
        Text(
            text = "Room ID : " + roomId,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = Color.White
        )
        IconButton(
            onClick = onClick,
            modifier = Modifier.background(color = cardBackground)
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Usename and Leave Room Options",
                tint = Color.White,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatTopBarPreview() {
    ChatTopBar(
        "12345", "Avishek", {}, {}, Modifier.shadow(12.dp, ambientColor = Color.Gray)
    )
}