package com.example.onechat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onechat.ui.theme.buttonSend
import com.example.onechat.ui.theme.cardBackground
import com.example.onechat.ui.theme.inputFieldBg

@Composable
fun ChatBottomBar(
    textValue: String,
    onValueChange: (String)-> Unit,
    onSendClick: (String) -> Unit,
    onFileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
        ) {
        var focusManager = LocalFocusManager.current

        TextField(
            value = textValue,
            modifier = Modifier.weight(1f),
            onValueChange = {newValue->
                onValueChange(newValue)
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = inputFieldBg,
                unfocusedContainerColor = inputFieldBg,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            placeholder = { Text("Type...", color = Color.Gray)},
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Unspecified
            ),
            keyboardActions = KeyboardActions(
                onSend = {
                    focusManager.clearFocus()
                }
            ),
            maxLines = 3
        )

        IconButton(
            onClick = onFileClick,
        ) {
            Icon(
                imageVector = Icons.Default.UploadFile,
                contentDescription = "Attach Any File to upload",
                tint = Color.Gray
            )
        }
        Button(
            onClick = { onSendClick(textValue) },
            enabled = textValue.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = buttonSend),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .padding(8.dp)
                .height(intrinsicSize = IntrinsicSize.Max)
        ){
            Text(
                text = "Send",
                fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }
    }
}