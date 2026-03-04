package org.example.project.com.calculator.presentation.components.buttonGroup

import androidx.compose.foundation.layout.Arrangement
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
import org.example.project.com.calculator.domain.usecase.AddDigitUseCase
import org.example.project.com.calculator.domain.usecase.CalculateExpressionUseCase
import org.example.project.com.calculator.domain.usecase.ClearDisplayUseCase
import org.example.project.com.calculator.domain.usecase.EvaluateResultUseCase
import org.example.project.com.calculator.presentation.viewmodel.CalculatorUiState
import org.example.project.com.calculator.presentation.viewmodel.CalculatorViewModel

@Composable
fun ButtonLineOne(viewModel: CalculatorViewModel){

    val Pink = Color(0xFF9457F3)

    val onClearClick: () -> Unit = remember { { viewModel.onButtonPressed("C") } }
    val onBackspaceClick: () -> Unit = remember { { viewModel.onButtonPressed("⌫") } }
    val onOperatorClick: (String) -> Unit = remember { { op -> viewModel.onButtonPressed(op) } }
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
            .height(70.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Card(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                contentColor = Pink,
                containerColor = Pink
            )
        ) {
            TextButton(
                onClick = {
                    onClearClick()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Pink,
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "C",
                    color = Color.Black,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Card(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                contentColor = Pink,
                containerColor = Pink
            )
        ) {
            TextButton(
                onClick = {
                    onBackspaceClick()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Pink,
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "⌫",
                    color = Color.Black,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Card(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                contentColor = Pink,
                containerColor = Pink
            )
        ) {
            TextButton(
                onClick = {
                    onOperatorClick("/")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Pink,
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "/",
                    color = Color.Black,
                    fontSize = 20.sp
                )
            }
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
}