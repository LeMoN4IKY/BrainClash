package com.example.brainclash.data

import android.content.Context
import android.util.Log


interface ISessionManager {
    fun saveUserSession(token: String, userName: String)
    fun getUserToken(): String?
}
/**
 * Менеджер локальной сессии пользователя на базе SharedPreferences
 * Дата создания: 10-12-2026
 */
class SessionManager(context: Context) : ISessionManager{
    private val prefs = context.applicationContext.getSharedPreferences(
        "brainclash_prefs",
        Context.MODE_PRIVATE
    )


    fun setOnboardingShow(){
        Log.d("SessionManager", "[SessionManager]:  Настройки — приветственные экраны пройдены")
        prefs.edit().putBoolean("onBoardingShow", true).apply()
    }
    fun isOnboardingShown(): Boolean = prefs.getBoolean("onBoardingShow", false)


    override fun saveUserSession(token: String, userName: String){
        Log.d("SessionManager", "[SessionManager]: Сессия — сохранён токен для пользователя $userName")
        prefs.edit()
            .putString("token", token)
            .putString("userName", userName)
            .apply()
    }
    override fun getUserToken(): String? = prefs.getString("token", null)
    fun getUserName(): String = prefs.getString("userName", "Гость") ?: "Гость"

    fun saveLastScreen(route: String){
        if (route != "GameImageScreen" && route != "GameCircleScreen" && route != "SplashScreen") {
            Log.d("SessionManager", "[SessionManager]: Навигация — сохранён последний экран $route")
            prefs.edit().putString("lastScreen", route).apply()
        }
    }

    fun getLastScreen(): String? = prefs.getString("lastScreen", null)

    fun logout(){
        Log.i("SessionManager", "[SessionManager]: Сессия — пользователь вышел из аккаунта")
        prefs.edit()
            .remove("token")
            .remove("userName")
            .remove("lastScreen")
            .apply()
    }
}