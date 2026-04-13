package org.example.project.com.calculator.presentation.viewmodel

import org.example.project.com.calculator.domain.usecase.AddDigitUseCase
import org.example.project.com.calculator.domain.usecase.CalculateExpressionUseCase
import org.example.project.com.calculator.domain.usecase.ClearDisplayUseCase
import org.example.project.com.calculator.domain.usecase.EvaluateResultUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.invoke
import kotlin.text.ifEmpty
 class CalculatorViewModel(
    private val addDigitUseCase: AddDigitUseCase,
    private val calculateExpressionUseCase: CalculateExpressionUseCase,
    private val clearDisplayUseCase: ClearDisplayUseCase,
    private val evaluateResultUseCase: EvaluateResultUseCase
) {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun onButtonPressed(buttonText: String) {
        when (buttonText) {
            in "0123456789" -> handleDigit(buttonText)
            "00" -> handleDigit("00")
            "." -> handleDecimalPoint()
            "+", "-", "*", "/" -> handleOperator(buttonText)
            "=" -> handleEquals()
            "C" -> handleClear()
            "⌫" -> handleBackspace()
        }
    }

    private fun handleDigit(digit: String) {
        val result = addDigitUseCase(
            AddDigitUseCase.Params(
                currentInput = _uiState.value.currentInput,
                digit = digit
            )
        )


        _uiState.update {
            it.copy(
                currentInput = result,
                isError = false,

            )
        }
    }

    private fun handleDecimalPoint() {
        val current = _uiState.value.currentInput
        if (!current.contains(".") && !current.isEmpty()) {
            _uiState.update { it.copy(currentInput = "$current.") }
        }

        /*if (!current.contains(".")) {
             val newInput = if (current.isEmpty()) "0." else "$current."
             // ...
         }*/

    }

    private fun handleOperator(operator: String) {
        val currentState = _uiState.value


        if (currentState.currentInput.isEmpty()) return

        if (currentState.currentOperator == null) {
            _uiState.update {
                it.copy(
                    previousInput = currentState.currentInput,
                    currentInput = "",
                    currentOperator = operator,
                    result = null
                )
            }
            return
        }

        if (currentState.previousInput.isEmpty()) {
            _uiState.update {
                it.copy(
                    previousInput = currentState.currentInput,
                    currentInput = "",
                    currentOperator = operator
                )
            }
        } /*else {
            val result = calculateExpressionUseCase(
                CalculateExpressionUseCase.Params(
                    leftOperand = currentState.previousInput,
                    rightOperand = currentState.currentInput,
                    operator = currentState.currentOperator ?: ""
                )
            )

        }*/

    }

    private fun handleEquals() {

        val currentState = _uiState.value
        
        if (
            currentState.currentInput.isEmpty() ||
            currentState.previousInput.isEmpty() ||
            currentState.currentOperator == null

        ) return



        val result = evaluateResultUseCase(
            EvaluateResultUseCase.Params(
                leftOperand = currentState.previousInput,
                rightOperand = currentState.currentInput,
                operator = currentState.currentOperator
            )
        )

        _uiState.update {
            it.copy(
                result = result,
                currentInput = result,
                previousInput = result,
                currentOperator = null,
            )
        }
    }

    private fun handleClear() {
        _uiState.update {clearDisplayUseCase()}

    }

    private fun handleBackspace() {
        val current = _uiState.value.currentInput
        if (current.isNotEmpty()) {
            _uiState.update {
                it.copy(currentInput = current.dropLast(1).ifEmpty { "0" })
            }
        }
    }
}