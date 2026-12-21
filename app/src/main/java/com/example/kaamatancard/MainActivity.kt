package com.example.kaamatancard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Main entry point for the Kaamatan Card page
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                KaamatanCardApp()
            }
        }
    }
}

@Composable
fun KaamatanCardApp() {
    // State to manage the logical flow of the 4 cards
    var currentStep by remember { mutableIntStateOf(1) }

    // Logic to select the appropriate image for each step[cite: 1]
    val imageResource = when (currentStep) {
        1 -> R.drawable.kaamatan1
        2 -> R.drawable.kaamatan2
        3 -> R.drawable.kaamatan3
        else -> R.drawable.kaamatan4
    }

    // Logic to select the corresponding greeting text[cite: 1]
    val greetingText = when (currentStep) {
        1 -> "M1 - Kotobian Tadau Tagazo do Kaamatan"
        2 -> "M2 - Happy Harvest Festival"
        3 -> "M3 - Selamat Menyambut Pesta Kaamatan"
        else -> "M4 - 丰收节快乐"
    }

    // Layout alignment: 1 image, 1 text, and 2 buttons[cite: 1]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Image Composable[cite: 1]
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(450.dp)
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Image(
                painter = painterResource(id = imageResource),
                contentDescription = "Kaamatan Image $currentStep",
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Greeting Text Composable[cite: 1]
        Text(
            text = greetingText,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 30.dp)
        )

        // Row for Previous and Next buttons to ensure correct alignment[cite: 1]
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Previous Button logic[cite: 1]
            Button(onClick = {
                if (currentStep > 1) currentStep-- else currentStep = 4
            }) {
                Text("Previous")
            }

            // Next Button logic[cite: 1]
            Button(onClick = {
                if (currentStep < 4) currentStep++ else currentStep = 1
            }) {
                Text("Next")
            }
        }
    }
}