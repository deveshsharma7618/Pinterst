package com.deveshsharma.pinterst.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChipFragment(){


    val horizontalScrollState = rememberScrollState(0)

    val chipsList = listOf("For you", "Photography", "Travel", "Architecture", "Forest", "Random", "Electron")
    var activeIndex by rememberSaveable {
        mutableIntStateOf(0)
    }


    Row(
        modifier = Modifier
            .padding(20.dp)
            .horizontalScroll(horizontalScrollState)
    ) {

        chipsList.forEach {
                item ->
            if(item == chipsList[activeIndex]){
                SpecialChip(item)
            }else{
                NormalChip(item)
            }
            Spacer(modifier = Modifier.width(10.dp))
        }
    }

}