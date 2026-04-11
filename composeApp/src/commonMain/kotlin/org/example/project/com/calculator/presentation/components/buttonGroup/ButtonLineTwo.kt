package org.example.project.com.calculator.presentation.components.buttonGroup

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.com.calculator.presentation.viewmodel.CalculatorViewModel

@Composable

fun ButtonLineTwo(viewModel: CalculatorViewModel) {


    val onDigitClick: (String) -> Unit = remember { { digit -> viewModel.onButtonPressed(digit) } }
    val onOperatorClick: (String) -> Unit = remember { { op -> viewModel.onButtonPressed(op) } }

    val Pink = Color(0xFF9457F3)

    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .height(70.dp),

        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CalculatorButton(
            modifier = Modifier.weight(0.25f),
            backgroundColor = Color.White,
            onClick = {onDigitClick("7")},
            text = "7",
        )

        CalculatorButton(
            modifier = Modifier.weight(0.25f),
            backgroundColor = Color.White,
            onClick = {onDigitClick("8")},
            text = "8",
        )

        CalculatorButton(
            modifier = Modifier.weight(0.25f),
            backgroundColor = Color.White,
            onClick = {onDigitClick("9")},
            text = "9",
        )

        CalculatorButton(
            modifier = Modifier.weight(0.25f),
            backgroundColor = Pink,
            onClick = {onOperatorClick("*")},
            text = "*",
        )
    }



    Spacer(modifier = Modifier.height(2.dp))

}