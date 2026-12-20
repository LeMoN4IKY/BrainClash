package com.example.brainclash.presentation.viewModel

import android.R.attr.name
import android.R.attr.password
import android.util.Log
import android.util.Log.e
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.brainclash.data.FakeNetworkClient
import com.example.brainclash.data.ISessionManager
import com.example.brainclash.data.SessionManager
import com.example.network.AuthRequestDto
import com.example.network.INetworkClient
import com.example.network.NetworkResult
import com.example.network.RetrofitNetworkClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
// для тестов стоит фейкнетворкклиент, для работы стоит retrofitNetworkClient
class AuthViewModel(private val networkClient: INetworkClient = FakeNetworkClient()): ViewModel(){
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    val regexEmail = Regex("^[a-z0-9]+@[a-z0-9]+\\.ru$")

    fun clearPassword(){
        Log.d("AuthViewModel", "[AuthViewModel]: Очистка пароля - успешно")
        _errorMessage.value = null
    }
      fun register(name: String,
                 email: String,
                 password: String,
                 sessionManager: ISessionManager,
                 onSuccess: () -> Unit)
    {
        if (name.isBlank() || email.isBlank()){
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация - неккоректные данные при регистрации")
            _errorMessage.value = "Заполните все поля"
            return
        }

         else if(password.length < 6){
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация - неккоректный пароль")
            _errorMessage.value = "Пароль должен содержать больше 5 символов"
            return
        }

        else if (!regexEmail.matches(email)){
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация - неккоректный email")
            _errorMessage.value = "Email должен быть в формате name@domenname.ru"
            return
        }

        Log.i("AuthViewModel", "[AuthViewModel]: Регистрация — отправка запроса для $email")
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val request = AuthRequestDto(
                    name = name.trim(),
                    email = email.trim(),
                    password = password.trim()
                )
                when (val result = networkClient.register(request)) {
                    is NetworkResult.Success -> {
                        Log.i(
                            "AuthViewModel",
                            "[AuthViewModel]: Регистрация — успешно создан аккаунт"
                        )
                        sessionManager.saveUserSession(result.data.token, result.data.user.name)
                        onSuccess()
                    }

                    is NetworkResult.Error -> {
                        Log.e(
                            "AuthViewModel",
                            "[AuthViewModel]: Ошибка регистрации — ${result.message}"
                        )
                        _errorMessage.value = result.message
                    }
                }
            } finally {
                _isLoading.value = false
            }
        }

    }

    fun login(
        email: String,
        password: String,
        sessionManager: ISessionManager,
        onSuccess: () -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация — пустые поля при входе")
            _errorMessage.value = "Заполните все поля"
            return
        } else if (password.length < 6) {
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация — короткий пароль при входе")
            _errorMessage.value = "Пароль должен содержать больше 5 символов"
            return
        } else if (!regexEmail.matches(email)) {
            Log.e("AuthViewModel", "[AuthViewModel]: Валидация — некорректный email при входе")
            _errorMessage.value = "Email должен быть в формате name@domenname.ru"
            return
        }

        Log.i("AuthViewModel", "[AuthViewModel]: Авторизация — отправка запроса для $email")
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val request = AuthRequestDto(
                    email = email.trim(),
                    password = password.trim()
                )
                when (val result = networkClient.login(request)) {
                    is NetworkResult.Success -> {
                        Log.i("AuthViewModel", "[AuthViewModel]: Авторизация — успешный вход")
                        sessionManager.saveUserSession(result.data.token, result.data.user.name)
                        onSuccess()
                    }
                    is NetworkResult.Error -> {
                        Log.e("AuthViewModel", "[AuthViewModel]: Ошибка входа — ${result.message}")
                        _errorMessage.value = result.message
                    }
                }
            } finally {
                _isLoading.value = false
            }
        }
    }


}