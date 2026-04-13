package org.example.project.com.calculator.domain.usecase

import org.example.project.com.calculator.domain.model.CalculatorOperation
import org.example.project.com.calculator.domain.model.Expression


class EvaluateResultUseCase {
    data class Params(
        val leftOperand: String,
        val rightOperand: String,
        val operator: String
    )

    operator fun invoke(params: Params): String {
        val left = params.leftOperand.toDoubleOrNull() ?: 0.0
        val right = params.rightOperand.toDoubleOrNull() ?: 0.0
        val operation = CalculatorOperation.fromSymbol(params.operator)
            ?: CalculatorOperation.Add

        val expression = Expression(left, right, operation)

        return expression.calculate().getOrNull()?.toString() ?: "⚠ Ошибка: Деление на 0"


    }
}