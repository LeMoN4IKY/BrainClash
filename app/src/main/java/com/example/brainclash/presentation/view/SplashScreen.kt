package com.example.brainclash.presentation.view



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.brainclash.data.SessionManager
import com.example.brainclash.presentation.viewModel.SplashScreenViewModel
import com.example.uikit.PinkLight
import com.example.uikit.PinkMain
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(controller: NavController, sessionManager: SessionManager,
                 viewModel: SplashScreenViewModel = viewModel()){
    LaunchedEffect(Unit)
    {

        delay(1500)
        val nextScreen = viewModel.getNextScreen(sessionManager = sessionManager)



        controller.navigate(nextScreen){
            popUpTo("SplashScreen"){
                inclusive = true
            }
        }


    }


    Box(Modifier.fillMaxSize().background(brush = Brush.horizontalGradient(
        colors = listOf(PinkMain, PinkLight)
    ))){

        Image(
            painter = painterResource(com.example.uikit.R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.height(100.dp).width(170.dp).align(Alignment.Center)
        )

        Image(
            painter = painterResource(com.example.uikit.R.drawable.graphics),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)
        )
    }
}