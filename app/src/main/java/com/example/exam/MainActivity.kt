package com.example.exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.exam.ui.theme.ExamTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ExamTheme {

                // STATE to track loading
                var isLoading by remember { mutableStateOf(true) }

                // delay for 1.5 seconds
                LaunchedEffect(Unit) {
                    delay(1500)
                    isLoading = false
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (!isLoading) FooterButtons()  // show footer only when loaded
                    }
                ) { innerPadding ->

                    if (isLoading) {
                        LoadingScreen()
                    } else {
                        TechConferenceScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
