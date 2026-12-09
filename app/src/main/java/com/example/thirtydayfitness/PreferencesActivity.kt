package com.example.thirtydayfitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Allows the user to choose and persist a workout location.
class PreferencesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use private SharedPreferences so the selection survives app restarts.
        val preferences = getSharedPreferences(
            "FitnessPreferences", MODE_PRIVATE
        )

        setContent {
            // Restore the saved selection, defaulting to Home on first launch.
            var workoutType by remember {
                mutableStateOf(
                    preferences.getString(
                        "workoutType", "Home"
                    ) ?: "Home"
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF161222))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "WORKOUT PREFERENCES",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Where would you like to exercise?",
                    color = Color(0xFFD1A3FF),
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Create one radio button for each available workout type.
                listOf("Home", "Gym").forEach { option ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = workoutType == option,
                            onClick = {
                                // Update the UI and save the new preference immediately.
                                workoutType = option
                                preferences.edit()
                                    .putString("workoutType", option)
                                    .apply()
                            },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = Color(0xFF9B5DE5),
                                unselectedColor = Color.White
                            )
                        )

                        Text(
                            text = "$option Workout",
                            color = Color.White,
                            fontSize = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Return to the existing home activity without creating a duplicate.
                Button(
                    onClick = { finish() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9B5DE5)
                    )
                ) {
                    Text("SAVE & RETURN")
                }
            }
        }
    }
}