package com.example.brainclash.presentation.view


import android.R.attr.contentDescription
import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Sms
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.key.Key.Companion.I
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.brainclash.data.SessionManager
import com.example.uikit.Dark
import com.example.uikit.DryBoxMenu
import com.example.uikit.PinkLight
import com.example.uikit.PinkMain
import com.example.uikit.R
import com.example.uikit.Zoloto
import kotlinx.coroutines.launch

@Composable
fun LandingScreen(controller: NavController, sessionManager: SessionManager){
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 36.dp, vertical = 20.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .border(1.5.dp, PinkMain, CircleShape)
                                .clickable { scope.launch { drawerState.close() } },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Закрыть",
                                tint = PinkMain,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))


                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(CircleShape)
                                .border(3.dp, color = PinkLight, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            // Сюда фото профиля
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "Stone Stellar",
                                color = PinkMain,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = Zoloto,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Gold Player", color = Zoloto, fontSize = 13.sp)
                            }
                        }
                    }

                    Spacer(Modifier.height(40.dp))


                    val menuItems = listOf(
                        Triple(Icons.Outlined.Person, "My Profile", "ProfileScreen"),
                        Triple(Icons.Outlined.EditCalendar, "Schedule", "ScheduleGameScreen"),
                        Triple(Icons.Outlined.CandlestickChart, "Statistics", "StatisticsScreen"),
                        Triple(Icons.Outlined.LocationOn, "Discover Combat", "DiscoverScreen"),
                        Triple(Icons.Outlined.Sms, "Chat", "ChatScreen"),
                        Triple(Icons.Outlined.Language, "Change Language", ""),
                        Triple(Icons.Outlined.LightMode, "Change App Skin", "")
                    )

                    menuItems.forEach { (icon, title, route) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    scope.launch { drawerState.close() }
                                    if (route.isNotEmpty()) {
                                        controller.navigate(route)
                                    }
                                }
                                .padding(vertical = 12.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = PinkMain,
                                modifier = Modifier.size(30.dp)
                            )
                            Spacer(Modifier.width(24.dp))
                            Text(
                                text = title,
                                color = Dark,
                                fontSize = 20.sp
                            )
                        }
                    }

                    Spacer(Modifier.weight(1f))


                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                scope.launch { drawerState.close() }
                                sessionManager.logout()
                                controller.navigate("LoginScreen"){
                                    popUpTo("LandingScreen"){
                                        inclusive = true
                                    }
                                }

                            }
                            .padding(vertical = 16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Logout,
                            contentDescription = null,
                            tint = PinkMain,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = "Logout",
                            color = Dark,
                            fontSize = 17.sp
                        )
                    }
                }
            }
        }
    ) {

    Box() {
            Column(
                Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            )
            {
                Row(
                    modifier = Modifier
                        .height(60.dp)
                        .fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically

                )
                {
                    IconButton(onClick = {scope.launch {
                        drawerState.open()
                    }}) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Меню",
                            tint = Color(0xFFDF4466),
                            modifier = Modifier.size(30.dp)
                        )
                    }


                    Row(verticalAlignment = Alignment.CenterVertically)
                    {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .border(1.dp, color = Color(0xFFDF4466), CircleShape),
                            contentAlignment = Alignment.Center
                        )
                        {

                        }

                        Spacer(Modifier.width(3.dp))
                        Text("name", color = Color.Black) //
                    }
                }

                LazyColumn(modifier = Modifier.weight(1f).fillMaxSize()) {
                    item {
                        DryBoxMenu(
                            textTop = "Schedule",
                            textBottom = "Easily schedule event/games\nthen find minded players for\nbattle.You up for it?",
                            imageRes = R.drawable.girls,
                            onClick = {controller.navigate("StatisticsScreen")})

                        Spacer(Modifier.height(10.dp))
                        DryBoxMenu(
                            textTop = "Statistics",
                            textBottom = "All data from previous and\nupcoming games can be found here",
                            imageRes = R.drawable.twoboys,
                            onClick = {controller.navigate("StatisticsScreen")})
                        Spacer(Modifier.height(10.dp))
                        DryBoxMenu(
                            textTop = "Discover Combats",
                            textBottom = "Find out what's new and compete\namong players with new\nchallenges and earn cash with\ngame points",
                            imageRes = R.drawable.telescope,
                            onClick = {controller.navigate("DiscoveryScreen")})
                        Spacer(Modifier.height(10.dp))
                        DryBoxMenu(
                            textTop = "Message Players",
                            textBottom = "Found the profile of a player\nthat interests you?Start a\n conversation",
                            imageRes = R.drawable.para,
                            onClick = {controller.navigate("ChatScreen")})

                        Spacer(Modifier.height(10.dp))
                    }
                }
            }
        }
    }
}