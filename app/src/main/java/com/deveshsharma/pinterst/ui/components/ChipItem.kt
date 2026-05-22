package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.deveshsharma.pinterst.ui.theme.ChipBackground
import com.deveshsharma.pinterst.ui.theme.GradientEnd
import com.deveshsharma.pinterst.ui.theme.GradientStart
import com.deveshsharma.pinterst.ui.theme.TextLightGray

@Composable
fun SpecialChip(label : String){
    val primaryGradient = Brush.horizontalGradient(
        colors = listOf(GradientStart, GradientEnd)
    )

    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(100))
            .background(brush = primaryGradient)
            .padding(horizontal = 10.dp, vertical = 5.dp)
    )
}

@Composable
fun NormalChip(label : String){
    Text(
        text = label,
        modifier = Modifier
            .clip(RoundedCornerShape(100))
            .background(ChipBackground)
            .padding(horizontal = 10.dp, vertical = 5.dp)
        , color = TextLightGray
    )
}