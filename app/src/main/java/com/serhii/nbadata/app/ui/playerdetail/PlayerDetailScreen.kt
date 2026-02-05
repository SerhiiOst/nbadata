package com.serhii.nbadata.app.ui.playerdetail

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.serhii.nbadata.app.R
import com.serhii.nbadata.app.ui.DefaultScaffold
import com.serhii.nbadata.app.ui.core.component.ScreenLoader
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.model.Team
import org.koin.androidx.compose.koinViewModel

@Composable
fun PlayerDetailScreen(
    onBackClick: () -> Unit,
    onTeamClick: (Int) -> Unit,
    playerId: Int,
    modifier: Modifier = Modifier,
    viewModel: PlayerDetailViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState()

    DefaultScaffold(
        modifier = modifier,
        onBackClick = onBackClick,
        title = "Player Detail",
    ) {
        AnimatedContent(
            targetState = state.value.isLoading,
        ) { isLoading ->
            if (isLoading) {
                ScreenLoader()
            } else if (state.value.player != null) {
                PlayerDetailContent(
                    player = state.value.player!!,
                    onAction = {
                        when (it) {
                            is PlayerDetailAction.OnTeamClick -> {
                                onTeamClick(it.teamId)
                            }
                        }
                    }
                )
            }
        }
    }

    LaunchedEffect(true) {
        viewModel.loadPlayerDetail(playerId)
    }
}

@Composable
fun PlayerDetailContent(
    player: Player,
    onAction: (PlayerDetailAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "${player.firstName} ${player.lastName}",
            style = MaterialTheme.typography.displayMedium,
            textAlign = TextAlign.Center,
        )
        Text(
            text = "Position: ${player.position}",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "Height: ${player.height}",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "Weight: ${player.weight}",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "College: ${player.college}",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            text = "Country: ${player.country}",
            style = MaterialTheme.typography.bodyLarge,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { onAction(PlayerDetailAction.OnTeamClick(player.team.id)) },
            shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(
                        text = "Player Team:",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Text(
                        text = player.team.fullName,
                        style = MaterialTheme.typography.titleLarge,
                    )
                }
                Icon(
                    painter = painterResource(id = R.drawable.ic_keyboard_arrow_right),
                    contentDescription = null,
                )
            }
        }
    }
}

@Preview
@Composable
fun PlayerDetailScreenPreview() {
    Surface {
        PlayerDetailContent(
            player = Player(
                id = 1,
                firstName = "Brian",
                lastName = "Smith",
                college = "NYC",
                country = "USA",
                team = Team(
                    id = 1,
                    fullName = "New York Doggos",
                    name = "NY Doggos",
                    abbreviation = "NYD",
                    city = "NYC",
                    conference = "Conference",
                    division = "North"
                ),
                position = "12",
                height = "180",
                weight = "75",
            ),
            onAction = {}
        )
    }
}