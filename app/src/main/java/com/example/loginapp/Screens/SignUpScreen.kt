package com.example.loginapp.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.loginapp.Components.TextFieldCustom
import com.example.loginapp.ui.theme.Deg1
import com.example.loginapp.ui.theme.Deg6
import com.example.loginapp.ui.theme.LoginAppTheme

@Composable
fun SignUpScreen(navController: NavController, x: PaddingValues){
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Brush.horizontalGradient(listOf( Deg6,Deg1))),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier
            .padding(vertical = 30.dp)
            .fillMaxWidth(),
        ){
            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .padding(start = 15.dp)
                    .size(35.dp)
                    .clickable(enabled = true,
                        onClick = {
                            navController.navigate(LoginScreenRoute)
                        }))
            Text(text = "Sign Up",
                style =  MaterialTheme.typography.displayLarge,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
        }
        Column(modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 120.dp))
            .background(Color.Black)
            .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextFieldCustom(false, "First Name")
            TextFieldCustom(false, "Last Name")
            TextFieldCustom(false, "Email")
            TextFieldCustom(isPassword = true, "Password")
            TextFieldCustom(true, "Confirm Password")
            Text("Sign Up",
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .padding(horizontal = 50.dp)
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(17.dp))
                    .background(Brush.horizontalGradient(listOf(Deg1, Deg6)))
                    .wrapContentHeight(Alignment.CenterVertically)
                    .clickable(enabled = true, onClick = {
                        navController.navigate(LoginScreenRoute)
                    }),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Row(modifier = Modifier
                .padding(horizontal = 50.dp, vertical = 15.dp)
                .fillMaxWidth()
            ){
                Text("Already have an account?",
                    modifier = Modifier
                        .weight(1f),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White)
                Text("Sign In",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(enabled = true, onClick = {
                        navController.navigate(LoginScreenRoute)
                    }))
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun SigUp() {
    LoginAppTheme {
        SignUpScreen(rememberNavController(), PaddingValues(1.dp))
    }
}