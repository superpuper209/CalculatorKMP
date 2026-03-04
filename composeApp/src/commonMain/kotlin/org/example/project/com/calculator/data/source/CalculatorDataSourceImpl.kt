package org.example.project.com.calculator.data.source

class CalculatorDataSourceImpl: CalculatorDataSource {
    private val history = mutableListOf<String>()

    override fun performCalculation (left: Double, right: Double, operator: String): Double  {
        return when (operator) {
            "+" -> left + right
            "-" -> left - right
            "*" -> left * right
            "/" -> if (right != 0.0) left / right else throw ArithmeticException("Деление на 0")
            else -> throw IllegalArgumentException("Неизвестный оператор: \$operator\"")
        }
    }

   override fun saveToHistory(expression: String, result: Double): Unit {
       history.add("$expression = $result")
   }

   override fun getCalculationHistory(): List<String> {
       return history.toList()
   }


   override fun clearHistory(): Unit {
        history.clear()
   }
}