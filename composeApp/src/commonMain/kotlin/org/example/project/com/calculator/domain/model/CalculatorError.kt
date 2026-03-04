package org.example.project.com.calculator.domain.model

sealed class CalculatorError(override val message: String): Throwable(message) {

    object DivisionByZero :CalculatorError("Деление на ноль")
    object InvalidInput : CalculatorError("Неверный ввод")
    object OverFlow : CalculatorError("Результат слишком большой")

}



