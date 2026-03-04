package org.example.project.com.calculator.domain.repository

interface CalculatorRepository {
    fun calculate (left: Double, right: Double, operator: String): Double
    fun clear(): Unit
    fun addHistory(exception: String, result: Double): Unit
    fun gitHistory(): List<String>

}