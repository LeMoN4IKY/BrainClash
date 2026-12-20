package com.example.network


import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService{
    @POST("auth/login")
    suspend fun login(@Body request: AuthRequestDto): Response<AuthResponseDto>

    @POST("auth/register")
    suspend fun register(@Body request: AuthRequestDto): Response<AuthResponseDto>

    @PUT("users/{id}")
    suspend fun updateProfile(@Path("id") id: Int, @Body player: UserDto): Response<UserDto>

    @GET("users/{id}")
    suspend fun getProfile(@Path("id") id: Int): Response<UserDto>

    @POST("auth/logout")
    suspend fun logout(@Header("Authorization") token: String): Response<Unit>

    @POST("combats")
    suspend fun createCombat(@Body card: CombatDto): Response<CombatDto>

    @GET("combats")
    suspend fun getCombats() : Response<List<CombatDto>>

    @GET("combats/{id}")
    suspend fun getCombatInfo(@Path("id") id: Int): Response<CombatDto>

    @POST("combats/{id}/join}")
    suspend fun joinCombat(@Path("id") id: Int): Response<CombatDto>

    @GET("users/{id}/statistics")
    suspend fun getStatistics(@Path("id") id: Int): Response<UserDto>

    @PUT("combats/{id}/result")
    suspend fun saveGameResult(@Path("id") id: Int, @Body result: GameResultDto): Response<Unit>


}