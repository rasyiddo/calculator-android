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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

    var display by remember {
        mutableStateOf("0")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = display,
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
            buttons = listOf("AC", "%", "÷", "×"),
            onButtonClick = { button ->
                if (button.all { it.isDigit() }) {
                    display = if (display == "0") {
                        button
                    } else {
                        display + button
                    }
                }
            }
        )

        CalculatorRow(
            buttons = listOf("7", "8", "9", "−"),
            onButtonClick = { button ->
                if (button.all { it.isDigit() }) {
                    display = if (display == "0") {
                        button
                    } else {
                        display + button
                    }
                }
            }
        )

        CalculatorRow(
            buttons = listOf("4", "5", "6", "+"),
            onButtonClick = { button ->
                if (button.all { it.isDigit() }) {
                    display = if (display == "0") {
                        button
                    } else {
                        display + button
                    }
                }
            }
        )

        CalculatorRow(
            buttons = listOf("1", "2", "3", "="),
            onButtonClick = { button ->
                if (button.all { it.isDigit() }) {
                    display = if (display == "0") {
                        button
                    } else {
                        display + button
                    }
                }
            }
        )

        CalculatorRow(
            buttons = listOf("0", ".", ""),
            onButtonClick = { button ->
                if (button.all { it.isDigit() }) {
                    display = if (display == "0") {
                        button
                    } else {
                        display + button
                    }
                }
            }
        )
    }
}

@Composable
fun CalculatorRow(
    buttons: List<String>,
    onButtonClick: (String) -> Unit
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
                        onButtonClick(buttonText)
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