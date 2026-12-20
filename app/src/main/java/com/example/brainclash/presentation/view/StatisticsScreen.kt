package com.example.brainclash.presentation.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.brainclash.R
import com.example.uikit.PinkLight
import com.example.uikit.PinkMain
import com.example.uikit.PinkText
import com.example.uikit.Poppins
import com.example.uikit.White

@Composable
fun StatisticsScreen(controller: NavController){
    Column(Modifier.fillMaxSize().background(White))
    {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 30.dp))
        {
            IconButton(onClick = { controller.popBackStack()})
            {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Назад",
                    tint = PinkText,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 40.dp))
        {

            Spacer(Modifier.height(36.dp))
            Text("Statistics",
                color = PinkText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = Poppins
            )

            Spacer(Modifier.height(16.dp))

            Box(Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(PinkMain, PinkLight)
                    )

                )
                .padding(10.dp), contentAlignment = Alignment.Center){
                Row(Modifier.fillMaxSize())
                {
                    Column(Modifier.fillMaxHeight().weight(1f))
                    {
                        Text("THIS WEEK EARNINGS",
                            color = White,
                            fontSize = 12.sp,
                            fontFamily = Poppins)

                        Spacer(Modifier.height(14.dp))

                        Text("\$240.00",
                            color = White,
                            fontSize = 30.sp,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.fillMaxHeight().weight(1f))
                    {
                        Image(
                            painter = painterResource(com.example.uikit.R.drawable.stats),
                            contentDescription = null,
                            modifier = Modifier.size(150.dp)
                        )
                    }


                }

            }

            Spacer(Modifier.height(25.dp))

            Text("Played Games",
                color = PinkText,
                fontFamily = Poppins,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold)

            Image(
                painter = painterResource(com.example.uikit.R.drawable.graphs),
                contentDescription = null,
                modifier = Modifier.size(300.dp).align(Alignment.CenterHorizontally)
            )



            Text("Scheduled Games",
                color = PinkText,
                fontFamily = Poppins,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold)

            Image(
                painter = painterResource(com.example.uikit.R.drawable.graphs2),
                contentDescription = null,
                modifier = Modifier.size(300.dp).align(Alignment.CenterHorizontally)
            )



        }
    }

}