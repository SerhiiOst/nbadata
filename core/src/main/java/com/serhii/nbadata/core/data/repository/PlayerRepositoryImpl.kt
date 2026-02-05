package com.serhii.nbadata.core.data.repository

import com.serhii.nbadata.core.data.remote.api.NbaDataApi
import com.serhii.nbadata.core.data.remote.mapper.toDomain
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.repository.PlayerRepository
import java.io.IOException

internal class PlayerRepositoryImpl(
    private val api: NbaDataApi,
) : PlayerRepository {
    override suspend fun getPlayerList(cursor: Int): Result<List<Player>> {
        return runCatching {
            api.getPlayerList(cursor).data.map { it.toDomain() }
        }.recoverCatching { throwable ->
            when (throwable) {
                is retrofit2.HttpException -> throw Exception("HTTP ${throwable.code()}: ${throwable.message()}")
                is IOException -> throw Exception("Network error")
                else -> throw throwable
            }
        }
    }

    override suspend fun getPlayer(playerId: Int): Result<Player> {
        return runCatching {
            val player = api.getPlayer(playerId)
            player.toDomain()
        }.recoverCatching { throwable ->
            when (throwable) {
                is retrofit2.HttpException -> throw Exception("HTTP ${throwable.code()}: ${throwable.message()}")
                is IOException -> throw Exception("Network error")
                else -> throw throwable
            }
        }
    }

    override suspend fun getPlayersByTeam(teamId: Int, cursor: Int): Result<List<Player>> {
        return runCatching {
            api.getPlayersByTeam(teamId, cursor).data.map { it.toDomain() }
        }.recoverCatching { throwable ->
            when (throwable) {
                is retrofit2.HttpException -> throw Exception("HTTP ${throwable.code()}: ${throwable.message()}")
                is IOException -> throw Exception("Network error")
                else -> throw throwable
            }
        }
    }
}