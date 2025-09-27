package com.example.loginapp.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.loginapp.Components.TextFieldCustom
import com.example.loginapp.ui.theme.Deg1
import com.example.loginapp.ui.theme.Deg6
import com.example.loginapp.ui.theme.LoginAppTheme

@Composable
fun LoginScreen(navController: NavController, x: PaddingValues){
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Brush.horizontalGradient(listOf( Deg6,Deg1))),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = "https://www.carlogos.org/car-logos/nissan-logo-2020-white.png",
            contentDescription = null,
            modifier = Modifier
                .padding(vertical = 90.dp)
                .height(75.dp)
                .width(75.dp),
            contentScale = ContentScale.Crop

        )
        
        Column(modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 120.dp))
            .background(Color.Black)
            .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("LogIn",
                modifier = Modifier.padding(bottom = 5.dp),
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                fontWeight = FontWeight.W500)
            TextFieldCustom(false, "Email")
            TextFieldCustom(isPassword = true, "Password")
            Text("Lets Go!",
                modifier = Modifier
                    .padding(vertical = 30.dp)
                    .padding(horizontal = 50.dp)
                    .fillMaxWidth()
                    .height(70.dp)
                    .clip(RoundedCornerShape(17.dp))
                    .background(Brush.horizontalGradient(listOf(Deg1, Deg6)))
                    .wrapContentHeight(Alignment.CenterVertically),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Row(modifier = Modifier
                .padding(horizontal = 50.dp, vertical = 35.dp)
                .fillMaxWidth()
            ){
                Text("Don´t have an account yet?",
                    modifier = Modifier
                        .weight(1f),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White)
                Text("Sign Up",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(enabled = true, onClick = {
                        navController.navigate(SignUpScreenRoute)
                    }))
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun LogIn() {
    LoginAppTheme {
        LoginScreen(rememberNavController(), PaddingValues(1.dp))
    }
}