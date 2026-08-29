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
import com.example.calculator.ui.theme.CalculatorTheme
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculatorTheme {
                CalculatorScreen()
            }
        }
    }
}
@Composable
fun CalculatorScreen() {

    var display by remember {
        mutableStateOf("0")
    }
    var firstNumber by remember {
        mutableStateOf<Double?>(null)
    }

    var operator by remember {
        mutableStateOf<String?>(null)
    }

    var isEnteringSecondNumber by remember {
        mutableStateOf(false)
    }

    fun calculate(
        first: Double,
        second: Double,
        operation: String
    ): Double? {

        return when (operation) {
            "+" -> first + second
            "−" -> first - second
            "×" -> first * second
            "÷" -> {
                if (second != 0.0) {
                    first / second
                } else {
                    null
                }
            }
            else -> null
        }
    }

    fun handleButtonClick(button: String) {

        when {

            // Tombol angka
            button.all { it.isDigit() } -> {

                display = if (isEnteringSecondNumber) {
                    isEnteringSecondNumber = false
                    button
                } else if (display == "0") {
                    button
                } else {
                    display + button
                }
            }

            // Tombol decimal
            button == "." -> {
                if (!display.contains(".")) {
                    display += "."
                }
            }

            // Tombol AC
            button == "AC" -> {
                display = "0"
                firstNumber = null
                operator = null
                isEnteringSecondNumber = false
            }

            // Tombol operator
            button in listOf("+", "−", "×", "÷") -> {

                val currentNumber = display.toDoubleOrNull()

                if (firstNumber == null) {

                    firstNumber = currentNumber
                    operator = button
                    isEnteringSecondNumber = true

                } else if (operator != null && currentNumber != null) {

                    val result = calculate(
                        firstNumber!!,
                        currentNumber,
                        operator!!
                    )

                    if (result != null) {

                        display = if (result % 1.0 == 0.0) {
                            result.toInt().toString()
                        } else {
                            result.toString()
                        }

                        firstNumber = result
                        operator = button
                        isEnteringSecondNumber = true

                    } else {

                        display = "Error"
                        firstNumber = null
                        operator = null
                        isEnteringSecondNumber = false
                    }
                }
            }

            // Tombol sama dengan
            button == "=" -> {

                val secondNumber = display.toDoubleOrNull()

                if (
                    firstNumber != null &&
                    secondNumber != null &&
                    operator != null
                ) {

                    val result = calculate(
                        firstNumber!!,
                        secondNumber,
                        operator!!
                    )

                    if (result != null) {

                        display = if (result % 1.0 == 0.0) {
                            result.toInt().toString()
                        } else {
                            result.toString()
                        }

                        firstNumber = null
                        operator = null
                        isEnteringSecondNumber = false

                    } else {

                        display = "Error"
                        firstNumber = null
                        operator = null
                        isEnteringSecondNumber = false
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = display,
            fontSize = 48.sp,
            color = MaterialTheme.colorScheme.onBackground,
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
            onButtonClick = ::handleButtonClick
        )

        CalculatorRow(
            buttons = listOf("7", "8", "9", "−"),
            onButtonClick = ::handleButtonClick
        )

        CalculatorRow(
            buttons = listOf("4", "5", "6", "+"),
            onButtonClick = ::handleButtonClick
        )

        CalculatorRow(
            buttons = listOf("1", "2", "3", "="),
            onButtonClick = ::handleButtonClick
        )

        CalculatorRow(
            buttons = listOf("0", ".", ""),
            onButtonClick = ::handleButtonClick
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

@Preview(
    name = "Light Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Preview(
    name = "Dark Mode",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun CalculatorPreview() {
    CalculatorTheme {
        CalculatorScreen()
    }
}