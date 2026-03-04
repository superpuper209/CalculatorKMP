package org.example.project.com.calculator.data.repository

import org.example.project.com.calculator.data.source.CalculatorDataSource
import org.example.project.com.calculator.domain.repository.CalculatorRepository

class CalculatorRepositoryImpl (
private val dataSource: CalculatorDataSource
) : CalculatorRepository {

   override fun calculate (left: Double, right: Double, operator: String): Double {
        val result = dataSource.performCalculation(left, right, operator)
        dataSource.saveToHistory("$left $right $operator", result)
        return result
   }
   override fun clear(): Unit {
        dataSource.clearHistory()
   }
   override fun addHistory(exception: String, result: Double): Unit {
        dataSource.saveToHistory(exception, result)
   }

   override fun gitHistory(): List<String> {
       return dataSource.getCalculationHistory()
   }

}