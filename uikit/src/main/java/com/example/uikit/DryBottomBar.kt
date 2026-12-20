package com.example.uikit

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Sms
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DryBottomBar(
    currentScreen: String?,
    onNavigate: (String) -> Unit
) {
    val leftItems = listOf(
        Triple(Icons.Outlined.CandlestickChart, "Statistics", "StatisticsScreen"),
        Triple(Icons.Outlined.LocationOn, "Discover", "DiscoverScreen")
    )
    val rightItems = listOf(
        Triple(Icons.Outlined.Sms, "Chat", "ChatScreen"),
        Triple(Icons.Outlined.Person, "Profile", "ProfileScreen")
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(106.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val barTop = 28.dp.toPx()
            val center = w / 2f
            val curveWidth = 74.dp.toPx()

            val path = Path().apply {
                moveTo(0f, barTop)
                lineTo(center - curveWidth, barTop)
                cubicTo(
                    center - curveWidth * 0.50f, barTop,
                    center - curveWidth * 0.42f, 0f,
                    center, 0f
                )
                cubicTo(
                    center + curveWidth * 0.42f, 0f,
                    center + curveWidth * 0.50f, barTop,
                    center + curveWidth, barTop
                )
                lineTo(w, barTop)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(path = path, color = PinkMain)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(78.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            leftItems.forEach { (icon, title, route) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigate(route) },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = title,
                        color = White,
                        fontSize = 12.sp,
                        fontWeight = if (currentScreen == route) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }

            Spacer(modifier = Modifier.width(86.dp))

            rightItems.forEach { (icon, title, route) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigate(route) },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = title,
                        color = White,
                        fontSize = 12.sp,
                        fontWeight = if (currentScreen == route) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 11.dp)
                .size(66.dp)
                .clip(CircleShape)
                .background(PinkMain)
                .border(4.dp, Color.White, CircleShape)
                .clickable { onNavigate("LandingScreen") },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.EditCalendar,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}
