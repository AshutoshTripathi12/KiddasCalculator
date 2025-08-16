```kotlin
package com.example.generatedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.generatedapp.ui.theme.GeneratedAppTheme
import net.objecthunter.exp4j.ExpressionBuilder
import java.lang.Exception

class MainViewModel : ViewModel() {
    var calculation by mutableStateOf("0")
        private set
    var result by mutableStateOf("0")
        private set

    fun onButtonPressed(button: String) {
        when (button) {
            "C" -> {
                calculation = "0"
                result = "0"
            }
            "=" -> {
                try {
                    val expression = ExpressionBuilder(calculation).build()
                    result = expression.evaluate().toString()
                    calculation = result
                } catch (e: Exception) {
                    result = "Error"
                }
            }
            else -> {
                if (calculation == "0" || calculation == "Error") calculation = ""
                val lastChar = calculation.lastOrNull()
                if (button.isOperator() && lastChar?.isOperator() == true) return
                if (button.isOperator() && calculation.isEmpty()) return
                calculation += button
            }
        }
    }
    private fun Char.isOperator(): Boolean = this in setOf('+', '-', '×', '÷')
}

@Composable
fun ChildrenCalculatorApp(viewModel: MainViewModel = viewModel()) {
    GeneratedAppTheme {
        // A surface container using the 'background' color from the theme
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colors.background
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Display(calculation = viewModel.calculation, result = viewModel.result)
                ButtonGrid(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun Display(calculation: String, result: String) {
    Box(modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
        .padding(16.dp), contentAlignment = Alignment.BottomEnd) {
        Text(
            text = if (calculation.length > 20) calculation.substring(0, 20) else calculation,
            fontSize = 48.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End,
            maxLines = 1, color = Color.Black
        )
        Text(
            text = result,
            fontSize = 24.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
fun ButtonGrid(viewModel: MainViewModel) {
    val buttons = listOf(
        "7", "8", "9", "÷",
        "4", "5", "6", "×",
        "1", "2", "3", "-",
        "0", ".", "+", "=", "C"
    )
    Column {
        buttons.chunked(4).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                row.forEach { button ->
                    Button(onClick = { viewModel.onButtonPressed(button) },
                        modifier = Modifier
                            .padding(8.dp)
                            .weight(1f)
                            .height(80.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(backgroundColor = if (button == "C") Color.Red else Color.LightGray)
                    ) {
                        Text(text = button, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChildrenCalculatorApp()
        }
    }
}
```