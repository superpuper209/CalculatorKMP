package org.example.project.com.calculator.data.source

interface CalculatorDataSource {

    fun performCalculation(left: Double, right: Double, operator: String): Double
    fun saveToHistory(expression: String, result: Double): Unit
    fun getCalculationHistory(): List<String>
    fun clearHistory(): Unit
}