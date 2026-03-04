package org.example.project.com.calculator.domain.usecase


class AddDigitUseCase

{
    data class Params(
        val currentInput: String,
        val digit: String
    )

    operator fun invoke(params: Params): String {
        val (currentInput, digit ) = params

        return when {
            currentInput == "0" && digit != "." -> digit
            currentInput == "0" && digit != "." -> "0."
            else -> currentInput + digit
        }
    }
}
