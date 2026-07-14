package com.example.onechat.ui.chat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onechat.R
import com.example.onechat.ui.theme.chatBoxMeColor
import com.example.onechat.ui.theme.chatBoxOtherColor
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatTime(timeStamp: String): String {
    return try {
        val dateTime = LocalDateTime.parse(timeStamp)

        dateTime.format(
            DateTimeFormatter.ofPattern("hh:mm a", Locale.getDefault())
        )
    } catch (e: Exception) {
        timeStamp
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MessageBox(
    useName: String, content: String, timeStamp: String, isMe: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.Transparent),
        horizontalArrangement = if (isMe) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {
        if (isMe) {
            Spacer(
                modifier = Modifier.width(100.dp)
            )
        }
        Card(
            modifier = Modifier
                .background(color = Color.Transparent)
                .padding(horizontal = 2.dp)
                .wrapContentWidth(), shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .background(
                        color = if (isMe) {
                            chatBoxMeColor
                        } else {
                            chatBoxOtherColor
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {

                if (!isMe) {
                    Image(
                        painter = painterResource(R.drawable.img),
                        contentDescription = null,
                        contentScale = ContentScale.Inside,
                        modifier = Modifier
                            .clip(shape = CircleShape)
                            .size(30.dp)
                            .border(0.5.dp, color = Color.Black, shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Column(
                ) {
                    Column(
                        verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = useName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isMe) {
                                Color.White
                            } else {
                                Color.Black
                            }
                        )
                        Text(
                            text = content, fontSize = 14.sp, maxLines = 6, color = if (isMe) {
                                Color.White
                            } else {
                                Color.Black
                            }
                        )
                    }
                    Text(
                        text = formatTime(timeStamp),
                        fontSize = 14.sp,
                        textAlign = TextAlign.End,
                        modifier = Modifier.align(Alignment.End),
                        color = if (isMe) {
                            Color.White
                        } else {
                            Color.Black
                        }
                    )
                }
            }
        }
        if (!isMe) {
            Spacer(
                modifier = Modifier.width(100.dp)
            )
        }
    }
}