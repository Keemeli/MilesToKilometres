package com.example.milestokilometers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MilesToKilometersTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    MilesToKilometersConverter()
                }
            }
        }
    }
}

@Composable
fun MilesToKilometersTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF6200EE),
            secondary = Color(0xFF03DAC6),
            background = Color.White,
            surface = Color.White
        ),
        content = content
    )
}

@Composable
fun MilesToKilometersConverter() {
    var miles by remember { mutableStateOf("") }
    var kilometers by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // Title
        Text(
            text = context.getString(R.string.title),
            fontSize = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Input field for miles
        OutlinedTextField(
            value = miles,
            onValueChange = { newValue ->
                miles = newValue
                // Convert miles to kilometers when user types
                kilometers = if (newValue.isNotEmpty()) {
                    try {
                        val milesValue = newValue.toDouble()
                        val kmValue = milesValue * 1.609
                        String.format("%.2f", kmValue)
                    } catch (e: NumberFormatException) {
                        ""
                    }
                } else {
                    ""
                }
            },
            label = { Text(context.getString(R.string.miles_label)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Display result
        if (kilometers.isNotEmpty()) {
            Text(
                text = kilometers,
                fontSize = 20.sp,
                color = Color.Black
            )
        }
    }
}
