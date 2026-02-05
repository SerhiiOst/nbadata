package com.serhii.nbadata.core.domain.repository

import com.serhii.nbadata.core.domain.model.Team

interface TeamRepository {
    suspend fun getTeam(teamId: Int): Result<Team>
}