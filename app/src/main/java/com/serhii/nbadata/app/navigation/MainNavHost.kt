package com.serhii.nbadata.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.serhii.nbadata.app.ui.core.component.ScreenLoader
import com.serhii.nbadata.app.ui.playerdetail.PlayerDetailScreen
import com.serhii.nbadata.app.ui.playerlist.PlayerListScreen
import com.serhii.nbadata.app.ui.teamdetail.TeamDetailScreen
import kotlinx.serialization.Serializable

@Composable
fun MainNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = PlayerListDestination,
    ) {
        composable<PlayerListDestination> {
            PlayerListScreen(
                onPlayerClick = { playerId ->
                    navController.navigate(PlayerDetailDestination(playerId))
                }
            )
        }
        composable<PlayerDetailDestination> {
            val destination = it.toRoute<PlayerDetailDestination>()
            PlayerDetailScreen(
                playerId = destination.playerId,
                onBackClick = { navController.popBackStack() },
                onTeamClick = { teamId ->
                    navController.navigate(TeamDetailDestination(teamId))
                }
            )
        }
        composable<TeamDetailDestination> {
            val destination = it.toRoute<TeamDetailDestination>()
            TeamDetailScreen(
                teamId = destination.teamId,
                onBackClick = { navController.popBackStack() },
                onPlayerClick = { playerId ->
                    navController.navigate(PlayerDetailDestination(playerId))
                }
            )
        }
    }
}

@Serializable
data object PlayerListDestination

@Serializable
data class PlayerDetailDestination(
    val playerId: Int,
)

@Serializable
data class TeamDetailDestination(
    val teamId: Int,
)