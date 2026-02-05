package com.serhii.nbadata.core.data.remote.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class TeamDetailResponse(
    val `data`: TeamResponse,
)

@Serializable
data class TeamResponse(
    val abbreviation: String?,
    val city: String?,
    val conference: String?,
    val division: String?,
    @SerializedName("full_name")
    val fullName: String?,
    val id: Int,
    val name: String
)