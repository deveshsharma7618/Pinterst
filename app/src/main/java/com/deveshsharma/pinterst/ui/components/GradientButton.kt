package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.GradientEnd
import com.deveshsharma.pinterst.ui.theme.GradientStart

@Composable
fun GradientButton(label : String, onClick : () -> Unit){

    val primaryGradient = Brush.horizontalGradient(
        colors = listOf(GradientStart, GradientEnd)
    )
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.8f).
            clip(RoundedCornerShape(10.dp)).
            background(brush = primaryGradient),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = AppWhite
        )
    ) {
        Text(label)
    }
}