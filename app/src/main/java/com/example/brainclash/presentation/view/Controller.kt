package com.example.brainclash.presentation.view

import android.util.Log.w
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.*

import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Sms
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MonotonicFrameClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.brainclash.data.SessionManager
import com.example.uikit.DryBottomBar
import com.example.uikit.White

@Composable
fun Controller(){

    val controller = rememberNavController()
    val step1 by controller.currentBackStackEntryAsState()
    val currentScreen = step1?.destination?.route

    val context = LocalContext.current

    val sessionManager = remember { SessionManager(context) }




    val list = listOf("OnboardingScreen", "RegisterScreen", "LoginScreen", "SplashScreen")

    LaunchedEffect(currentScreen)
    {
        if (currentScreen != null && currentScreen !in list){
            sessionManager.saveLastScreen(currentScreen)
        }
    }







    Scaffold(containerColor = Color.Transparent,

        bottomBar = {
            if (currentScreen !in list) {
                DryBottomBar(
                    currentScreen = currentScreen,
                    onNavigate = { route ->
                        controller.navigate(route) {
                            popUpTo(controller.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }


    ) {innerPadding->
        NavHost(
            navController = controller,
            startDestination = "SplashScreen",
            enterTransition = { fadeIn(animationSpec = tween(150)) },
            exitTransition = { fadeOut(animationSpec = tween(150)) },
            popEnterTransition = { fadeIn(animationSpec = tween(150)) },
            popExitTransition = { fadeOut(animationSpec = tween(150)) },
            modifier = Modifier.padding(
                top = if(currentScreen == "SplashScreen")0.dp else innerPadding.calculateTopPadding(),
                bottom = if (currentScreen !in list) 78.dp else if(currentScreen == "SplashScreen")0.dp else innerPadding.calculateBottomPadding()
            )
        ){
            composable("StatisticsScreen"){
                StatisticsScreen(controller = controller)

            }

            composable("DiscoveryScreen"){
               DiscoveryScreen()

            }

            composable("LandingScreen"){
                LandingScreen(controller = controller, sessionManager = sessionManager)

            }

            composable("ChatScreen"){
                ChatScreen()

            }

            composable("ProfileScreen"){
               ProfileScreen()

            }
            composable("RegisterScreen")
            {
                RegisterScreen(controller = controller, sessionManager = sessionManager)
            }

            composable("SplashScreen")
            {
                SplashScreen(controller = controller, sessionManager = sessionManager)
            }

            composable( "OnboardingScreen" ){
                OnboardingScreen(controller = controller, sessionManager = sessionManager)
            }

            composable("LoginScreen")
            {
                LoginScreen(controller = controller, sessionManager = sessionManager)
            }
        }
    }
}