package com.example.kaamatancard

import android.os.Bundle
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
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


data class GreetingCard(
    val imageResource: Int,
    val greetingText: String
)

val greetingCards = listOf(
    GreetingCard(
        imageResource = R.drawable.kaamatan1,
        greetingText = "M1 - Kotobian Tadau Tagazo do Kaamatan"
    ),
    GreetingCard(
        imageResource = R.drawable.kaamatan2,
        greetingText = "M2 - Happy Harvest Festival"
    ),
    GreetingCard(
        imageResource = R.drawable.kaamatan3,
        greetingText = "M3 - Selamat Menyambut Pesta Kaamatan"
    ),
    GreetingCard(
        imageResource = R.drawable.kaamatan4,
        greetingText = "M4 - 丰收节快乐"
    )
)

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

    val currentCard = greetingCards[currentStep - 1]

    val context = LocalContext.current

    val shareGreeting = {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, currentCard.greetingText)
        }

        val shareIntent = Intent.createChooser(
            sendIntent,
            "Share Kaamatan Greeting"
        )

        context.startActivity(shareIntent)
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
                painter = painterResource(id = currentCard.imageResource),
                contentDescription = "Kaamatan Image $currentStep",
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Greeting Text Composable[cite: 1]
        Text(
            text = currentCard.greetingText,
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

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "$currentStep of ${greetingCards.size}",
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = shareGreeting) {
            Text("Share")
        }
    }
}