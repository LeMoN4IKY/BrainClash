package com.example.network

import android.util.Log
import retrofit2.Response
import java.io.IOException


suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): NetworkResult<T>{
    return try {
        Log.d("safeApiCall", "[safeApiCall]: Запрос - отправка данных на сервер")
        val response = apiCall()
        if (response.isSuccessful && response.body() != null){

            Log.d("NetworkClient", "[NetworkClient]: Ответ — успешно получен код ${response.code()}")
            NetworkResult.Success(response.body()!!)

        }else{
            Log.e("NetworkClient", "[NetworkClient]: Ошибка сервера — код ${response.code()}")
            NetworkResult.Error("Ошибка сервера ${response.code()}")
        }

    }catch (e: IOException){
        Log.e("safeApiCall", "[safeApiCall]: Ошибка сети - нет подключения к интернету")
        NetworkResult.Error("Нет подключения к интернету ")
    }catch (e: Exception){
        Log.e("NetworkClient", "[NetworkClient]: Сбой — ${e.localizedMessage}")
        NetworkResult.Error("Неизвестна ошибка ${e.localizedMessage} ")
    }
}