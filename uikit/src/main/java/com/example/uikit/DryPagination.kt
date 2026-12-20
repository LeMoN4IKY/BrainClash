package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp


@Composable
fun DryPagination(
    totalPages: Int,
    currentPages: Int,
    modifier: Modifier = Modifier
){

    Row(modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp))
    {
        repeat(totalPages){value ->
            val isSelected = value == currentPages
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(if(isSelected) PinkMain else PinkMain.copy(0.3f))
            ){}

        }
    }
}