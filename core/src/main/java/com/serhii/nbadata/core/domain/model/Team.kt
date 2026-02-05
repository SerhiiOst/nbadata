package com.serhii.nbadata.core.domain.model

data class Team(
    val id: Int,
    val fullName: String,
    val name: String,
    val abbreviation: String,
    val city: String,
    val conference: String,
    val division: String,
)
