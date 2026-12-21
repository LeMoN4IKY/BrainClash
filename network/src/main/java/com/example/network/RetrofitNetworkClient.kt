package com.example.network

import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Абстракция сетевого клиента для взаимодействия с REST API
 * Дата создания: 09-12-2026
 */
interface INetworkClient{
    suspend fun login(request: AuthRequestDto): NetworkResult<AuthResponseDto>
    suspend fun register(request: AuthRequestDto): NetworkResult<AuthResponseDto>
    suspend fun updateProfile(id: Int, player: UserDto): NetworkResult<UserDto>
    suspend fun getProfile(id: Int): NetworkResult<UserDto>
    suspend fun logout(token: String): NetworkResult<Unit>
    suspend fun createCombat(card: CombatDto): NetworkResult<CombatDto>
    suspend fun getCombats(): NetworkResult<List<CombatDto>>
    suspend fun getCombatInfo(id: Int): NetworkResult<CombatDto>
    suspend fun joinCombat(id: Int): NetworkResult<CombatDto>
    suspend fun getStatics(id: Int): NetworkResult<UserDto>
    suspend fun saveGameResult(id: Int, result: GameResultDto): NetworkResult<Unit>
}

/**
 * Реализация сетевого клиента на базе Retrofit с безопасным вызовом запросов
 * Дата создания: 09-12-2026
 */
class RetrofitNetworkClient(baseUrl: String = "https://example.com/"): INetworkClient{

    private val logging = HttpLoggingInterceptor().apply{
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()
    private val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    override suspend fun login(request: AuthRequestDto): NetworkResult<AuthResponseDto> {
        return safeApiCall { api.login(request) }
    }

    override suspend fun register(request: AuthRequestDto): NetworkResult<AuthResponseDto> {
        return safeApiCall { api.register(request) }
    }

    override suspend fun updateProfile(
        id: Int,
        player: UserDto
    ): NetworkResult<UserDto> {
        return safeApiCall { api.updateProfile(id, player) }
    }

    override suspend fun getProfile(id: Int): NetworkResult<UserDto> {
        return safeApiCall { api.getProfile(id) }
    }

    override suspend fun logout(token: String): NetworkResult<Unit> {
        return safeApiCall { api.logout(token) }
    }

    override suspend fun createCombat(card: CombatDto): NetworkResult<CombatDto> {
        return safeApiCall { api.createCombat(card) }
    }

    override suspend fun getCombats(): NetworkResult<List<CombatDto>> {
        return safeApiCall { api.getCombats() }
    }

    override suspend fun getCombatInfo(id: Int): NetworkResult<CombatDto> {
        return safeApiCall { api.getCombatInfo(id) }
    }

    override suspend fun joinCombat(id: Int): NetworkResult<CombatDto> {
        return safeApiCall { api.joinCombat(id) }
    }

    override suspend fun getStatics(id: Int): NetworkResult<UserDto> {
        return safeApiCall { api.getStatistics(id) }
    }

    override suspend fun saveGameResult(
        id: Int,
        result: GameResultDto
    ): NetworkResult<Unit> {
        return safeApiCall { api.saveGameResult(id,result) }
    }

}