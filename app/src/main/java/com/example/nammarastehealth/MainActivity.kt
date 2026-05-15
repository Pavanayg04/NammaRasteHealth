package com.example.nammarastehealth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nammarastehealth.ui.navigation.AppNavigation
import com.example.nammarastehealth.ui.theme.NammaRasteHealthTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            NammaRasteHealthTheme {
                AppNavigation()
            }
        }
    }
}