package com.example.brainclash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.brainclash.presentation.view.Controller
import com.example.brainclash.ui.theme.BrainClashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setOnExitAnimationListener { splash ->

            splash.view.animate()
                .alpha(0f)
                .setDuration(400)
                .withEndAction {
                    splash.remove()
                }
                .start()

        }
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Controller()
            }
        }
    }
}
