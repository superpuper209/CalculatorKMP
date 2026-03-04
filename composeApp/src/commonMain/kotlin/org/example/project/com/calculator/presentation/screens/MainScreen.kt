package org.example.project.com.calculator.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.StateFlow
import org.example.project.com.calculator.domain.usecase.AddDigitUseCase
import org.example.project.com.calculator.domain.usecase.CalculateExpressionUseCase
import org.example.project.com.calculator.domain.usecase.ClearDisplayUseCase
import org.example.project.com.calculator.domain.usecase.EvaluateResultUseCase
import org.example.project.com.calculator.presentation.components.buttonGroup.ButtonLineFive
import org.example.project.com.calculator.presentation.components.buttonGroup.ButtonLineFour
import org.example.project.com.calculator.presentation.components.buttonGroup.ButtonLineOne
import org.example.project.com.calculator.presentation.components.buttonGroup.ButtonLineThree
import org.example.project.com.calculator.presentation.components.buttonGroup.ButtonLineTwo
import org.example.project.com.calculator.presentation.components.display.CalculatorDisplay
import org.example.project.com.calculator.presentation.viewmodel.CalculatorUiState
import org.example.project.com.calculator.presentation.viewmodel.CalculatorViewModel
import kotlin.sequences.ifEmpty


@Composable
fun MainScreen() {

    val viewModel = remember { CalculatorViewModel(
        addDigitUseCase = AddDigitUseCase(),
        calculateExpressionUseCase = CalculateExpressionUseCase(),
        clearDisplayUseCase = ClearDisplayUseCase(),
        evaluateResultUseCase = EvaluateResultUseCase()
    ) }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val displayText = when {
        uiState.result != null -> uiState.result
        uiState.currentOperator != null && uiState.previousInput.isNotEmpty() -> {
            "${uiState.previousInput} ${uiState.currentOperator} ${uiState.currentInput.ifEmpty { "0" }}"
        }

        else -> uiState.currentInput.ifEmpty { "0" }
    }

    Column(

        modifier = Modifier.fillMaxSize().background(Color.LightGray),
        verticalArrangement = Arrangement.SpaceBetween,

    ) {

        if (displayText != null) {
            CalculatorDisplay(displayText)
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(bottom = 16.dp),
            verticalArrangement = Arrangement.Bottom,


            ) {
            ButtonLineOne(viewModel= viewModel)
            ButtonLineTwo(viewModel= viewModel)
            ButtonLineThree(viewModel = viewModel)
            ButtonLineFour(viewModel = viewModel)
            ButtonLineFive(viewModel = viewModel)
        }
    }
}
