package com.serhii.nbadata.core.data.remote.mapper

import com.serhii.nbadata.core.data.remote.dto.PlayerDetailResponse
import com.serhii.nbadata.core.data.remote.dto.PlayerResponse
import com.serhii.nbadata.core.domain.model.Player

internal fun PlayerResponse.toDomain() = Player(
    id = id,
    firstName = firstName,
    lastName = lastName,
    college = college.orEmpty(),
    country = country.orEmpty(),
    team = team.toDomain(),
    position = position,
    height = height.orEmpty(),
    weight = weight.orEmpty(),
)

internal fun PlayerDetailResponse.toDomain() = data.toDomain()