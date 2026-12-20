package com.example.network

import android.content.Context

/**
 * Класс-обёртка для безопасного возврата результата сетевого запроса
 * Дата создания: 09-12-2026
 */
sealed class NetworkResult<out T>{
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String) : NetworkResult<Nothing>()
}