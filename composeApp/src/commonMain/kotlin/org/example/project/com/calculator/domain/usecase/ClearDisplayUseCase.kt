package org.example.project.com.calculator.domain.usecase

import org.example.project.com.calculator.presentation.viewmodel.CalculatorUiState

class ClearDisplayUseCase {

    operator fun invoke(): CalculatorUiState {
        return CalculatorUiState()
    }

}