package com.example.brainclash.presentation.viewModel

import androidx.lifecycle.ViewModel
import com.example.brainclash.data.SessionManager

class SplashScreenViewModel: ViewModel() {

    fun getNextScreen(sessionManager: SessionManager): String{
        return when{
            !sessionManager.isOnboardingShown() -> "OnboardingScreen"
            sessionManager.getUserToken() == null -> "RegisterScreen"
            else -> sessionManager.getLastScreen() ?: "LandingScreen"
        }

    }

}