package com.example.calculatorcompose.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculatorcompose.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel = viewModel()) {

    val display by viewModel.display

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(text = display, fontSize = 40.sp)
        }

        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )

        Column {
            buttons.forEach { row ->
                Row {
                    row.forEach { text ->
                        Button(
                            onClick = {
                                when (text) {
                                    "C" -> viewModel.onClearClick()
                                    "=" -> viewModel.onEqualClick()
                                    "+", "-", "*", "/" -> viewModel.onOperatorClick(text)
                                    else -> viewModel.onNumberClick(text)
                                }
                            },
                            modifier = Modifier
                                .padding(4.dp)
                                .weight(1f)
                        ) {
                            Text(text, fontSize = 20.sp)
                        }
                    }
                }
            }
        }
    }
}