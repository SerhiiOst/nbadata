package com.serhii.nbadata.core.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PlayerListResponse(
    val `data`: List<PlayerResponse>,
    val meta: MetaResponse
)