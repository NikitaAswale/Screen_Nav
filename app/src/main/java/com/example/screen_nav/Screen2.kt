package com.example.screen_nav

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Screen2(navController: NavController){
    Box(modifier = Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            //Top Bar
            Row(modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White)
                .padding( 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start)
            {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "")

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically) {

                    Text(
                        "Screen2",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

            }

            //Middle part
            Column(modifier = Modifier.fillMaxSize()
                .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center)
            {
                Icon(imageVector = Icons.Default.LocationOn, contentDescription = "",
                    tint = Color(0xFFFF7F00),
                    modifier = Modifier.size(100.dp)
                        .clip(shape = CircleShape)
                        .background(color = Color(0xFFFFE0B2))
                        .padding(28.dp))

                Spacer(Modifier.height(24.dp))

                Text("You have arrived at Screen 2!",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(16.dp))

                Text("You've successfully navigated to the next part of the journey.",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp),
                    color = Color.Gray,
                    textAlign = TextAlign.Center)

                Spacer(Modifier.height(24.dp))

                Button(onClick = {navController.navigate("Screen3")},
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7F00),)
                ) {
                    Text("Continue",
                        modifier = Modifier.padding(8.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White)
                }

                Spacer(Modifier.height(12.dp))

                Button(onClick = {navController.navigate("Screen1")},
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFE0B2))
                ) {
                    Text("Go Back",
                        modifier = Modifier.padding(8.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFFFF7F00))
                }
            }
        }

            //Bottom Bar
        Row(modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.Bottom,
            )
        {
            Row(
                modifier = Modifier.fillMaxWidth().background(color = Color.White),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Home, contentDescription = "",
                    modifier = Modifier.padding(16.dp).size(30.dp)
                )

                Icon(
                    imageVector = Icons.Default.Info, contentDescription = "",
                    modifier = Modifier.padding(16.dp).size(30.dp),
                    tint = Color(0xFFFF7F00)
                )

                Icon(
                    imageVector = Icons.Default.Person, contentDescription = "",
                    modifier = Modifier.padding(16.dp).size(30.dp)
                )
            }
        }

    }
}