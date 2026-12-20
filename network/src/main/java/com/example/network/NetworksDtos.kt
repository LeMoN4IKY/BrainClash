package com.example.network

/**
 * Модели данных (DTO) для обмена с REST Api
 * Дата создания: 09.12.26
 */
data class AuthRequestDto(
    val email: String,
    val password: String,
    val name: String? = null
)


data class AuthResponseDto(
    val token: String,
    val user: UserDto
)

data class UserDto(
    val id: String,
    val name: String,
    val email: String,
    val avatar: String? = null,
    val weekEarnings: Int = 0,
    val circleWins: Int = 0,
    val imageWins: Int = 0,
    val scheduledGames: Int = 0
)

data class CombatDto(
    val id: String,
    val category: String,
    val dateTime: String,
    val creatorName: String,
    val opponentName: String? = null,
    val imageUrl: String? = null,
    val isFinished: Boolean = false
)

data class GameResultDto(
    val combatId: String,
    val isWin: Boolean,
    val timeSeconds: Int
)