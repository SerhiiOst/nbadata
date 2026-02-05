package com.serhii.nbadata.core.domain.model

data class Player(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val college: String,
    val country: String,
    val team: Team,
    val position: String,
    val height: String,
    val weight: String,
)
