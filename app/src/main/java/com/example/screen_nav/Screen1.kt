package com.example.screen_nav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Screen1(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column() {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .background(color = Color.White)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            )

            //Top Part
            {
                Text(
                    "Screen 1",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            //Middle part

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            )
            {
                Icon(
                    imageVector = Icons.Default.AccountCircle, contentDescription = "",
                    modifier = Modifier.size(120.dp)
                        .padding(bottom = 16.dp),
                    tint = Color(0xFFFF7F00)
                )

                Text(
                    "Welcome",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    "Your personalized learning journey started here. Explore courses, track progress, and achieve your goals.",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(24.dp))

                androidx.compose.material3.Button(
                    onClick = {navController.navigate("Screen2")},
                    modifier = Modifier.fillMaxWidth()
                        .size(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7F00))
                ) {
                    Text(
                        text = "Go to Screen 2",
                        textAlign = TextAlign.Center,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    "VERSION 1.0",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = Color.LightGray
                )
            }
        }

            //Bottom part

            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Bottom
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Home, contentDescription = "",
                        tint = Color(0xFFFF7F00),
                        modifier = Modifier.padding(12.dp).size(30.dp)
                    )
                    Icon(
                        imageVector = Icons.Default.Search, contentDescription = "",
                        modifier = Modifier.padding(12.dp).size(30.dp)
                    )

                    Icon(
                        imageVector = Icons.Default.Person, contentDescription = "",
                        modifier = Modifier.padding(12.dp).size(30.dp)
                    )
                }
            }
        }
    }
