package com.example.thirtydayfitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Receives workout information from MainActivity through intent extras.
class SecondaryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Read the day and workout type, using safe defaults if extras are missing.
        val day = intent.getIntExtra("day", 1)

        val workoutType = intent.getStringExtra(
            "workoutType"
        ) ?: "Home"

        setContent {
            WorkoutScreen(
                day = day,
                workoutType = workoutType,
                onBack = { finish() }
            )
        }
    }
}

// Render the workout details using the information received from the intent.
@Composable
fun WorkoutScreen(
    day: Int,
    workoutType: String,
    onBack: () -> Unit
) {
    val purple = Color(0xFFB388FF)

    // Select exercises that match the saved workout location.
    val exercises = if (workoutType == "Gym") {
        listOf(
            "10 Minute Treadmill",
            "12 Leg Press",
            "12 Dumbbell Curls",
            "12 Lat Pulldowns",
            "12 Chest Press"
        )
    } else {
        listOf(
            "20 Jumping Jacks",
            "15 Squats",
            "10 Push-ups",
            "20 Second Plank",
            "15 Lunges"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF12121C))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "DAY $day",
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold,
            color = purple
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (workoutType == "Gym")
                "GYM WORKOUT"
            else
                "HOME WORKOUT",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Every step makes you stronger!",
            fontSize = 17.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(36.dp))

        // Display each exercise in its own card.
        exercises.forEach { exercise ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF242438)
                )
            ) {
                Text(
                    text = exercise,
                    modifier = Modifier.padding(18.dp),
                    color = Color.White,
                    fontSize = 17.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(36.dp))

        // Finish this activity and return to the home screen.
        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = purple
            )
        ) {
            Text(
                text = "BACK TO HOME",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }
    }
}