@file:Suppress("INFERRED_TYPE_VARIABLE_INTO_EMPTY_INTERSECTION_WARNING")

package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.com.calculator.domain.usecase.AddDigitUseCase
import org.example.project.com.calculator.domain.usecase.CalculateExpressionUseCase
import org.example.project.com.calculator.domain.usecase.ClearDisplayUseCase
import org.example.project.com.calculator.domain.usecase.EvaluateResultUseCase
import org.example.project.com.calculator.presentation.screens.MainScreen
import org.example.project.com.calculator.presentation.viewmodel.CalculatorViewModel



@Composable
@Preview
fun App() {
    MaterialTheme {

        Column(
            modifier = Modifier.safeContentPadding().fillMaxSize()
        ) {


            MainScreen()

        }

    }
}