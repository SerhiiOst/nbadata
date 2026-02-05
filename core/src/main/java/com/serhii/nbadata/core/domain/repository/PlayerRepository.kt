package com.serhii.nbadata.core.domain.repository

import com.serhii.nbadata.core.domain.model.Player

interface PlayerRepository {
    suspend fun getPlayerList(cursor: Int): Result<List<Player>>
    suspend fun getPlayer(playerId: Int): Result<Player>
    suspend fun getPlayersByTeam(teamId: Int, cursor: Int): Result<List<Player>>
}