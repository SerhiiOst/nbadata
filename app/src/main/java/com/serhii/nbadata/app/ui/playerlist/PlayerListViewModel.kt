package com.serhii.nbadata.app.ui.playerlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.repository.PlayerRepository
import com.serhii.nbadata.core.util.PaginationConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PlayerListViewModel(
    private val playerRepository: PlayerRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PlayerListState())
    val state: StateFlow<PlayerListState> = _state.asStateFlow()

    private var currentCursor = 0

    init {
        loadPlayers()
    }

    fun loadPlayers() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val result = playerRepository.getPlayerList(currentCursor)

            result.onSuccess { data ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        initialDataLoaded = true,
                        playerList = it.playerList + data,
                        isLastItemLoaded = data.size < PaginationConfig.ITEMS_PER_PAGE,
                    )
                }
                currentCursor += data.size
            }.onFailure {
                //TODO add Timber for logging
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}

data class PlayerListState(
    val isLoading: Boolean = false,
    val playerList: List<Player> = emptyList(),
    val isLastItemLoaded: Boolean = false,
    val initialDataLoaded: Boolean = false,
)