package org.example.project.com.calculator.presentation.components.buttonGroup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    textColor: Color = Color.Black,
    fontSize: TextUnit = 20.sp,
    shape: Shape = RoundedCornerShape(12.dp)

) {

            Card(
                modifier = modifier
                    .fillMaxHeight()
                    .padding(2.dp),
                shape = shape,
                colors = CardDefaults.cardColors(
                    contentColor = backgroundColor,
                    containerColor = backgroundColor
                )
            ) {
                TextButton(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = backgroundColor,
                    ),
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = text,
                        color = textColor,
                        fontSize = fontSize,
                        fontWeight = FontWeight.Medium
                    )
                }
        }

}
