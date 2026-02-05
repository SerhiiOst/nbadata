package com.serhii.nbadata.core.data.remote.mapper

import com.serhii.nbadata.core.data.remote.dto.TeamDetailResponse
import com.serhii.nbadata.core.data.remote.dto.TeamResponse
import com.serhii.nbadata.core.domain.model.Team

internal fun TeamResponse.toDomain() = Team(
    id = id,
    name = name,
    fullName = fullName ?: name,
    abbreviation = abbreviation.orEmpty(),
    city = city.orEmpty(),
    conference = conference.orEmpty(),
    division = division.orEmpty(),
)

internal fun TeamDetailResponse.toDomain() = data.toDomain()