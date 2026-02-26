package com.example.screen_nav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.screen_nav.ui.theme.Screen_NavTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Screen_NavTheme {
                NavComponent()
            }
        }
    }
}

    @Composable
    fun NavComponent() {

        val navController = rememberNavController() // to define the state of the navigation

        NavHost(navController = navController, startDestination = "Screen1")
        {
            composable("Screen1") {
                Screen1(navController = navController)
            }

            composable("Screen2") {
                Screen2(navController = navController)
            }

            composable ("Screen3"){
                Screen3(navController = navController)
            }
        }
    }