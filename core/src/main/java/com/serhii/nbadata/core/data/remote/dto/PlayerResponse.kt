package com.serhii.nbadata.core.data.remote.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class PlayerDetailResponse(
    val `data`: PlayerResponse,
)

@Serializable
data class PlayerResponse(
    val id: Int,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    val college: String?,
    val country: String?,
    val height: String?,
    val position: String,
    val team: TeamResponse,
    val weight: String?,
)