package com.example.kalkulatorpamterapan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CalculatorApp()
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    val calculatorState = remember { CalculatorState() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CalculatorDisplay(state = calculatorState)
            Spacer(modifier = Modifier.height(24.dp))
            CalculatorButtons(state = calculatorState)
        }
    }
}

@Composable
fun CalculatorDisplay(state: CalculatorState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color.DarkGray, shape = RoundedCornerShape(12.dp))
            .padding(20.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        Text(
            text = state.displayValue,
            fontSize = 40.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun CalculatorButtons(state: CalculatorState) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Row 1 - Clear, Backspace, Divide, Multiply
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton(
                text = "C",
                color = Color(0xFF333333),
                onClick = { state.clear() },
                modifier = Modifier.weight(1f)
            )
            CalculatorButton(
                text = "⌫",
                color = Color(0xFF333333),
                onClick = { state.backspace() },
                modifier = Modifier.weight(1f)
            )
            CalculatorButton(
                text = "÷",
                color = Color(0xFFFF9800),
                onClick = { state.setOperator("/") },
                modifier = Modifier.weight(1f)
            )
            CalculatorButton(
                text = "×",
                color = Color(0xFFFF9800),
                onClick = { state.setOperator("*") },
                modifier = Modifier.weight(1f)
            )
        }

        // Row 2 - 7, 8, 9, Subtract
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton("7", onClick = { state.inputNumber("7") }, modifier = Modifier.weight(1f))
            CalculatorButton("8", onClick = { state.inputNumber("8") }, modifier = Modifier.weight(1f))
            CalculatorButton("9", onClick = { state.inputNumber("9") }, modifier = Modifier.weight(1f))
            CalculatorButton(
                text = "−",
                color = Color(0xFFFF9800),
                onClick = { state.setOperator("-") },
                modifier = Modifier.weight(1f)
            )
        }

        // Row 3 - 4, 5, 6, Add
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton("4", onClick = { state.inputNumber("4") }, modifier = Modifier.weight(1f))
            CalculatorButton("5", onClick = { state.inputNumber("5") }, modifier = Modifier.weight(1f))
            CalculatorButton("6", onClick = { state.inputNumber("6") }, modifier = Modifier.weight(1f))
            CalculatorButton(
                text = "+",
                color = Color(0xFFFF9800),
                onClick = { state.setOperator("+") },
                modifier = Modifier.weight(1f)
            )
        }

        // Row 4 - 1, 2, 3, Equals
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton("1", onClick = { state.inputNumber("1") }, modifier = Modifier.weight(1f))
            CalculatorButton("2", onClick = { state.inputNumber("2") }, modifier = Modifier.weight(1f))
            CalculatorButton("3", onClick = { state.inputNumber("3") }, modifier = Modifier.weight(1f))
            CalculatorButton(
                text = "=",
                color = Color(0xFFFF9800),
                onClick = { state.calculate() },
                modifier = Modifier.weight(1f)
            )
        }

        // Row 5 - 0, Decimal
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorButton("0", onClick = { state.inputNumber("0") }, modifier = Modifier.weight(1f))
            CalculatorButton(".", onClick = { state.inputDecimal() }, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    color: Color = Color(0xFF333333),
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .background(color, shape = RoundedCornerShape(24.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 28.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

class CalculatorState {
    var currentValue by mutableStateOf("0")
        private set

    private var previousValue: String? = null
    private var operator: String? = null
    private var shouldResetValue: Boolean = false

    val displayValue: String
        get() = currentValue

    fun inputNumber(number: String) {
        if (shouldResetValue || currentValue == "Error") {
            currentValue = "0"
            shouldResetValue = false
        }
        currentValue = if (currentValue == "0") number else currentValue + number
    }

    fun inputDecimal() {
        if (shouldResetValue || currentValue == "Error") {
            currentValue = "0"
            shouldResetValue = false
        }
        if (!currentValue.contains(".")) {
            currentValue += "."
        }
    }

    fun setOperator(op: String) {
        if (operator != null && !shouldResetValue) {
            calculate()
        }
        previousValue = currentValue
        operator = op
        shouldResetValue = true
    }

    fun calculate() {
        val prev = previousValue?.toDoubleOrNull()
        val curr = currentValue.toDoubleOrNull()
        if (operator == null || prev == null || curr == null) return

        val result = when (operator) {
            "+" -> prev + curr
            "-" -> prev - curr
            "*" -> prev * curr
            "/" -> if (curr == 0.0) Double.NaN else prev / curr
            else -> curr
        }

        if (result.isNaN() || result.isInfinite()) {
            currentValue = "Error"
            operator = null
            previousValue = null
            shouldResetValue = true
            return
        }

        currentValue = formatResult(result)
        operator = null
        previousValue = null
        shouldResetValue = true
    }

    private fun formatResult(result: Double): String {
        val asLong = result.toLong()
        return if (result == asLong.toDouble()) {
            asLong.toString()
        } else {
            result.toBigDecimal().stripTrailingZeros().toPlainString()
        }
    }

    fun clear() {
        currentValue = "0"
        previousValue = null
        operator = null
        shouldResetValue = false
    }

    fun backspace() {
        if (currentValue == "Error") {
            currentValue = "0"
            shouldResetValue = false
            return
        }
        currentValue = if (currentValue.length > 1) {
            currentValue.dropLast(1)
        } else {
            "0"
        }
    }
}
