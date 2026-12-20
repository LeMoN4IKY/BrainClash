package com.example.uikit

import android.R.attr.contentDescription
import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DryBoxMenu(textTop: String, textBottom: String, onClick:() -> Unit,imageRes: Int? = null,){
    Box(modifier = Modifier
        .fillMaxWidth()
        .clickable{onClick()}
        .height(200.dp)
        .shadow(
            elevation = 16.dp,
            shape = RoundedCornerShape(16.dp),
            ambientColor = PinkMain.copy(alpha = 0.5f),
            spotColor = PinkDarkShadow.copy(alpha = 0.3f)
        )
        .clip(RoundedCornerShape(12.dp))
        .background(
            brush = Brush.horizontalGradient(
                colors = listOf(PinkLight, PinkMain)
            )
        )
        .padding(horizontal = 30.dp)
        .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center)
    {
        Row(modifier = Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.Center)
        {
            Column(Modifier.weight(1f))
            {
                Text(textTop, color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 16.sp)

                Spacer(Modifier.height(20.dp))

                Text(textBottom, color = Color.White,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,)

                Spacer(Modifier.height(10.dp))


                    Icon(  imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )



            }

            Spacer(Modifier.width(10.dp))
            imageRes?.let { img ->
            Image(
                painter = painterResource(id = img),
                contentDescription = null,
                modifier = Modifier.size(110.dp)
            )
        }
        }

    }

}