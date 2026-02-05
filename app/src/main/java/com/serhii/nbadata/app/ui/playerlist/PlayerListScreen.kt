package com.serhii.nbadata.app.ui.playerlist

import androidx.compose.animation.AnimatedContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.serhii.nbadata.app.ui.DefaultScaffold
import com.serhii.nbadata.app.ui.core.PlayerList
import com.serhii.nbadata.app.ui.core.PlayerListAction
import com.serhii.nbadata.app.ui.core.component.ScreenLoader
import org.koin.androidx.compose.koinViewModel

@Composable
fun PlayerListScreen(
    onPlayerClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PlayerListViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState()
    DefaultScaffold(
        modifier = modifier,
        onBackClick = null,
    ){
        AnimatedContent(
            targetState = state.value.initialDataLoaded,
        ) { initialDataLoaded ->
            if (!initialDataLoaded) {
                ScreenLoader()
            } else {
                PlayerList(
                    playerList = state.value.playerList,
                    isLastItemLoaded = state.value.isLastItemLoaded,
                    onAction = {
                        when (it) {
                            is PlayerListAction.OnScrollToBottom -> {
                                viewModel.loadPlayers()
                            }

                            is PlayerListAction.OnPlayerClick -> {
                                onPlayerClick(it.playerId)
                            }
                        }
                    },
                )
            }
        }
    }
}

