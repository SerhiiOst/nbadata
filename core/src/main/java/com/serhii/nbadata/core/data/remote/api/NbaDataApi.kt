package com.serhii.nbadata.core.data.remote.api

import com.serhii.nbadata.core.data.remote.dto.PlayerDetailResponse
import com.serhii.nbadata.core.data.remote.dto.PlayerListResponse
import com.serhii.nbadata.core.data.remote.dto.TeamDetailResponse
import com.serhii.nbadata.core.util.PaginationConfig
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface NbaDataApi {
    @GET("players")
    suspend fun getPlayerList(
        @Query("cursor") cursor: Int,
        @Query("per_page") perPage: Int = PaginationConfig.ITEMS_PER_PAGE,
    ): PlayerListResponse

    @GET("players/{id}")
    suspend fun getPlayer(
        @Path("id") playerId: Int,
    ): PlayerDetailResponse

    @GET("teams/{id}")
    suspend fun getTeam(
        @Path("id") playerId: Int,
    ): TeamDetailResponse

    @GET("players")
    suspend fun getPlayersByTeam(
        @Query("team_ids[]") teamId: Int,
        @Query("cursor") cursor: Int,
        @Query("per_page") perPage: Int = PaginationConfig.ITEMS_PER_PAGE,
    ): PlayerListResponse
}