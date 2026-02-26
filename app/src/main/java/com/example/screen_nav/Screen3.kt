package com.example.screen_nav

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.sync.Mutex

@Composable
fun Screen3(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Profile Setup",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }

        Spacer(Modifier.height(32.dp))


        Icon(
            imageVector = Icons.Default.Person, contentDescription = "",
            Modifier.clip(CircleShape).background(Color(0xFFFF7F00)).size(120.dp).padding(16.dp),
            tint = Color.White
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "Upload Photo",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(Modifier.height(6.dp))

        Text(
            "Tap to add a profile picture",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "Full Name",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            modifier = Modifier.align(alignment = Alignment.Start).padding(bottom = 6.dp)
        )
        OutlinedTextField(
            value = "", onValueChange = {},
            label = {
                Text(
                    "e.g. Alex Johnson",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.LightGray
                )
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.align(alignment = Alignment.Start)
                .fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "Learning Goal",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            modifier = Modifier.align(alignment = Alignment.Start).padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = "", onValueChange = {},
            label = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Select your primary goal",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )

                    Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = "")
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.align(alignment = Alignment.Start)
                .fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(Color.Black,
                Color.LightGray)
        )

        Spacer(Modifier.height(32.dp))

        Text(
            "Interest",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black,
            modifier = Modifier.align(alignment = Alignment.Start)
        )

        Spacer(Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        )
        {
            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFE0B2)),
                border = BorderStroke(1.dp, Color(0xFFFF7F00))
            )
            {
                Text(
                    "Design",
                    fontSize = 14.sp,
                    color = Color(0xFFFF7F00)
                )
            }

            Spacer(Modifier.width(4.dp))

            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            )
            {
                Text(
                    "Coding",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(Modifier.width(4.dp))

            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFE0B2)),
                border = BorderStroke(1.dp, Color(0xFFFF7F00))
            )
            {
                Text(
                    "Business",
                    fontSize = 14.sp,
                    color = Color(0xFFFF7F00)
                )
            }


        }


        Spacer(Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        )
        {
            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            )
            {
                Text(
                    "Marketing",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(Modifier.width(4.dp))

            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            )
            {
                Text(
                    "Data Science",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(Modifier.width(4.dp))

            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            )
            {
                Text(
                    "Writing",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }


        }

        Spacer(Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        )
        {
            Button(
                onClick = {},
                modifier = Modifier,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray)
            )
            {
                Text(
                    " + Add More",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

        }

        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom) {

            Button(
                onClick = {},
                colors = ButtonDefaults
                    .buttonColors(containerColor = Color(0xFFFF7F00)),
                shape = RoundedCornerShape(16.dp),
            )
            {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Complete Setup",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(8.dp)
                    )
                    Spacer(Modifier.width(4.dp))

                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("Step 3 to 3",
                color = Color.LightGray)
        }
    }
}
