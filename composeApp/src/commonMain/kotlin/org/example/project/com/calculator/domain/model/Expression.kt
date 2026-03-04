package org.example.project.com.calculator.domain.model

data class Expression(
    val leftOperand: Double,
    val rightOperand: Double,
    val operation: CalculatorOperation
) {
    fun calculate(): Result<Double> {
        return try {
            val result = when (operation) {
                CalculatorOperation.Add -> leftOperand + rightOperand
                CalculatorOperation.Subtract -> leftOperand - rightOperand
                CalculatorOperation.Multiply -> leftOperand * rightOperand
                CalculatorOperation.Divide -> {
                    if (rightOperand == 0.0) {
                        return Result.failure(CalculatorError.DivisionByZero)
                    }
                    leftOperand / rightOperand
                }
            }
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(CalculatorError.InvalidInput)
        }
    }
}