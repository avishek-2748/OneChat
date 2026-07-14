package com.example.onechat.ui.Home

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.onechat.ui.theme.inputFieldBg

@Composable
fun HomeTextField(
    value: String,
    placeholdertext: String,
    isSinngle: Boolean,
    onValueChange: (String) -> Unit,
    keyboardAction : KeyboardActions,
    keyboardOptions: KeyboardOptions
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = inputFieldBg,
            unfocusedContainerColor = inputFieldBg,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        placeholder = { Text(placeholdertext, color = Color.Gray) },
        singleLine = isSinngle,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardAction
    )
}