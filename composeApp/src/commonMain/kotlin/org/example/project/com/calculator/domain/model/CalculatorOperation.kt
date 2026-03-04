package org.example.project.com.calculator.domain.model

sealed class CalculatorOperation(val symbol: String) {
    object Add : CalculatorOperation("+")
    object Subtract : CalculatorOperation("-")
    object Multiply : CalculatorOperation("*")
    object Divide : CalculatorOperation("/")

    companion object {
        fun fromSymbol(symbol: String): CalculatorOperation? {
            return when (symbol) {
                "+" -> Add
                "-" -> Subtract
                "*" -> Multiply
                "/" -> Divide
                else -> null
            }
        }
    }
}