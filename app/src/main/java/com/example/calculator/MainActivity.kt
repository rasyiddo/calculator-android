package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculatorScreen()
        }
    }
}

@Composable
fun CalculatorScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "0",
            fontSize = 48.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.End
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        CalculatorRow(
            buttons = listOf("AC", "%", "÷", "×")
        )

        CalculatorRow(
            buttons = listOf("7", "8", "9", "−")
        )

        CalculatorRow(
            buttons = listOf("4", "5", "6", "+")
        )

        CalculatorRow(
            buttons = listOf("1", "2", "3", "=")
        )

        CalculatorRow(
            buttons = listOf("0", ".", "")
        )
    }
}

@Composable
fun CalculatorRow(
    buttons: List<String>
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        buttons.forEach { buttonText ->

            if (buttonText.isNotEmpty()) {

                Button(
                    onClick = {
                        // Belum melakukan apa-apa
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = buttonText,
                        fontSize = 20.sp
                    )
                }

            } else {

                Spacer(
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}