package com.example.loginapp.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultShadowColor
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loginapp.ui.theme.LoginAppTheme
import com.example.loginapp.ui.theme.TextFieldBG1
import com.example.loginapp.ui.theme.TextFieldBG2

@Composable
fun TextFieldCustom(isPassword: Boolean = false, label: String) {
    var input by remember { mutableStateOf("") }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 15.dp)
            .padding(horizontal = 50.dp)
            .clip(RoundedCornerShape(17.dp))
            .background(Brush.horizontalGradient(listOf(TextFieldBG1, TextFieldBG2)))
            .padding(7.dp)
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            singleLine = true,
            label = { Text(label)},
            placeholder = { if (isPassword) {
                Text("")
            } else if (label == "Email"){
                Text(
                    "mail@example.com",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.LightGray
                )
            }else if (label == "First Name"){
                Text(
                    "Carlos",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.LightGray
                )
            }else {
                Text(
                    "Morrison",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.LightGray
                )
            }},
            shape = RoundedCornerShape(15.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent
            ),
            visualTransformation = if (isPassword) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun LogIn() {
    LoginAppTheme {
        TextFieldCustom(false, "Hola")
    }
}