package org.example.project.com.calculator.presentation.viewmodel

data class CalculatorUiState(
    val currentInput: String = "",
    val previousInput: String = "",
    val currentOperator: String? = null,
    val result: String? = null,
    val isError: Boolean = false,
    val errorMessage: String? = null
)



