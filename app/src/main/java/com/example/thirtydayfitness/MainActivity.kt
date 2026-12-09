package com.example.thirtydayfitness

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Entry point for the fitness challenge and navigation to other activities.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FitnessHomeScreen(
                // Read the latest saved preference each time a workout is opened.
                onStartClick = {
                    val preferences = getSharedPreferences(
                        "FitnessPreferences", MODE_PRIVATE
                    )

                    val workoutType = preferences.getString(
                        "workoutType", "Home"
                    ) ?: "Home"

                    val intent = Intent(
                        this,
                        SecondaryActivity::class.java
                    )

                    // Pass the selected day and workout type to the secondary activity.
                    intent.putExtra("day", 1)
                    intent.putExtra("workoutType", workoutType)
                    startActivity(intent)
                },
                // Open the preferences screen using an explicit intent.
                onSettingsClick = {
                    val intent = Intent(
                        this,
                        PreferencesActivity::class.java
                    )
                    startActivity(intent)
                },
                // Open the help screen using an explicit intent.
                onHelpClick = {
                    val intent = Intent(
                        this,
                        HelpActivity::class.java
                    )
                    startActivity(intent)
                }
            )
        }
    }
}

// Display the home screen and delegate button events to the activity.
@Composable
fun FitnessHomeScreen(
    onStartClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onHelpClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF141020))
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "30-DAY FITNESS CHALLENGE",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center,
            lineHeight = 38.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your journey starts today!",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFFCB9CFF),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Taking the first step is already a victory. " +
                    "Stay motivated, believe in yourself, and " +
                    "become stronger every day!",
            fontSize = 17.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            lineHeight = 26.sp
        )

        Spacer(modifier = Modifier.height(42.dp))

        Button(
            onClick = onStartClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF9B5DE5)
            )
        ) {
            Text(
                text = "GET STARTED",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = onSettingsClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(
                1.dp, Color(0xFF9B5DE5)
            )
        ) {
            Text(
                text = "SETTINGS",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFCB9CFF)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onHelpClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(
                1.dp, Color(0xFF9B5DE5)
            )
        ) {
            Text(
                text = "HELP",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFCB9CFF)
            )
        }
    }
}