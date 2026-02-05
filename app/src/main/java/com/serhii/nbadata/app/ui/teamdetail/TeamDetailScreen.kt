package com.serhii.nbadata.app.ui.teamdetail

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.serhii.nbadata.app.ui.DefaultScaffold
import com.serhii.nbadata.app.ui.core.PlayerList
import com.serhii.nbadata.app.ui.core.PlayerListAction
import com.serhii.nbadata.app.ui.core.component.ScreenLoader
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.model.Team
import org.koin.androidx.compose.koinViewModel

@Composable
fun TeamDetailScreen(
    onBackClick: () -> Unit,
    onPlayerClick: (Int) -> Unit,
    teamId: Int,
    modifier: Modifier = Modifier,
    viewModel: TeamDetailViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState()

    DefaultScaffold(
        modifier = modifier,
        onBackClick = onBackClick,
        title = "Team Detail",
    ) {
        AnimatedContent(
            targetState = state.value.initialDataLoaded,
        ) { initialDataLoaded ->
            if (!initialDataLoaded) {
                ScreenLoader()
            } else if (state.value.team != null) {
                TeamDetailContent(
                    team = state.value.team!!,
                    teamPlayers = state.value.teamPlayers,
                    isLastItemLoaded = state.value.isLastItemLoaded,
                    onAction = {
                        when (it) {
                            is PlayerListAction.OnPlayerClick -> {
                                onPlayerClick(it.playerId)
                            }

                            PlayerListAction.OnScrollToBottom -> {
                                viewModel.loadTeamPlayers(teamId)
                            }
                        }
                    }
                )
            }
        }
    }

    LaunchedEffect(true) {
        viewModel.loadTeamDetail(teamId)
    }
}


@Composable
fun TeamDetailContent(
    team: Team,
    teamPlayers: List<Player>,
    isLastItemLoaded: Boolean,
    onAction: (PlayerListAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    PlayerList(
        modifier = modifier,
        playerList = teamPlayers,
        isLastItemLoaded = isLastItemLoaded,
        onAction = onAction,
        header = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${team.name} (${team.abbreviation})",
                    style = MaterialTheme.typography.displayMedium,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Full Name: ${team.fullName}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "City: ${team.city}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Division: ${team.division}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Conference: ${team.conference}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Team Players:",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    )
}