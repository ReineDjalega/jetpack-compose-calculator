package com.example.calculatorcompose.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculatorcompose.logic.CalculatorEngine

class CalculatorViewModel : ViewModel() {

    private val engine = CalculatorEngine()

    var display = mutableStateOf("")

    private var expressionDisplay = ""
    private var firstNumber: Double? = null
    private var operator: String? = null
    private var newNumber = false

    fun onNumberClick(number: String) {
        if (newNumber) {
            expressionDisplay += number
            newNumber = false
        } else {
            expressionDisplay += number
        }
        display.value = expressionDisplay
    }

    fun onOperatorClick(op: String) {
        firstNumber = expressionDisplay
            .substringAfterLast(" ")
            .toDoubleOrNull() ?: display.value.toDoubleOrNull()
        operator = op
        expressionDisplay = display.value + " $op "
        display.value = expressionDisplay
        newNumber = true
    }

    fun onEqualClick() {
        val secondNumber = expressionDisplay
            .trim()
            .substringAfterLast(" ")
            .toDoubleOrNull()
        if (firstNumber != null && secondNumber != null && operator != null) {
            val result = engine.calculate(firstNumber!!, secondNumber, operator!!)
            display.value = result.toString()
            expressionDisplay = result.toString()
            firstNumber = null
            operator = null
            newNumber = false
        }
    }

    fun onClearClick() {
        display.value = ""
        expressionDisplay = ""
        firstNumber = null
        operator = null
        newNumber = false
    }
}