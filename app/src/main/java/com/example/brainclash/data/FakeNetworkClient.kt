package com.example.brainclash.data

import com.example.network.*
// для тестов
class FakeNetworkClient : INetworkClient {
    override suspend fun register(request: AuthRequestDto): NetworkResult<AuthResponseDto> {
        return NetworkResult.Success(
            AuthResponseDto(
                token = "fake_token_777",
                user = UserDto(
                    id = "1",
                    name = request.name ?: "User",
                    email = request.email
                )
            )
        )
    }

    override suspend fun updateProfile(
        id: Int,
        player: UserDto
    ): NetworkResult<UserDto> {
        TODO("Not yet implemented")
    }

    override suspend fun getProfile(id: Int): NetworkResult<UserDto> {
        TODO("Not yet implemented")
    }

    override suspend fun logout(token: String): NetworkResult<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun createCombat(card: CombatDto): NetworkResult<CombatDto> {
        TODO("Not yet implemented")
    }

    override suspend fun getCombats(): NetworkResult<List<CombatDto>> {
        TODO("Not yet implemented")
    }

    override suspend fun getCombatInfo(id: Int): NetworkResult<CombatDto> {
        TODO("Not yet implemented")
    }

    override suspend fun joinCombat(id: Int): NetworkResult<CombatDto> {
        TODO("Not yet implemented")
    }

    override suspend fun getStatics(id: Int): NetworkResult<UserDto> {
        TODO("Not yet implemented")
    }

    override suspend fun saveGameResult(
        id: Int,
        result: GameResultDto
    ): NetworkResult<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun login(request: AuthRequestDto): NetworkResult<AuthResponseDto> {
        return if (request.email == "test@mail.ru" && request.password == "123456") {
            NetworkResult.Success(
                AuthResponseDto(
                    token = "fake_token_777",
                    user = UserDto(
                        id = "1",
                        name = "TestUser",
                        email = request.email
                    )
                )
            )
        } else {
            NetworkResult.Error("Неверный логин или пароль")
        }
    }
}
