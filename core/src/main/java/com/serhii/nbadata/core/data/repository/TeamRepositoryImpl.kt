package com.serhii.nbadata.core.data.repository

import com.serhii.nbadata.core.data.remote.api.NbaDataApi
import com.serhii.nbadata.core.data.remote.mapper.toDomain
import com.serhii.nbadata.core.domain.model.Team
import com.serhii.nbadata.core.domain.repository.TeamRepository
import java.io.IOException

internal class TeamRepositoryImpl(
    private val api: NbaDataApi,
) : TeamRepository {
    override suspend fun getTeam(teamId: Int): Result<Team> {
        return runCatching {
            val team = api.getTeam(teamId)
            team.toDomain()
        }.recoverCatching { throwable ->
            when (throwable) {
                is retrofit2.HttpException -> throw Exception("HTTP ${throwable.code()}: ${throwable.message()}")
                is IOException -> throw Exception("Network error")
                else -> throw throwable
            }
        }
    }
}