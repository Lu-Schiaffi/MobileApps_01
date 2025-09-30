package com.example.schiaffi_parcial01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.schiaffi_parcial01.ui.theme.SchiaffiParcial01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SchiaffiParcial01Theme {
                val navController = rememberNavController()
                NavHost(
                    navController, startDestination = "page1"
                ){
                    composable("page1"){Page1(navController)}
                    composable("page2"){Page2(navController)}
                }

            }
        }
    }
}

