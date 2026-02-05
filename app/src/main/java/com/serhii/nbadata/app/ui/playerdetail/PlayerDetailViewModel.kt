package com.serhii.nbadata.app.ui.playerdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PlayerDetailViewModel(
    private val playerRepository: PlayerRepository,
): ViewModel() {
    private val _state = MutableStateFlow(PlayerDetailState())
    val state: StateFlow<PlayerDetailState> = _state.asStateFlow()

    fun loadPlayerDetail(playerId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val result = playerRepository.getPlayer(playerId)

            result.onSuccess { data ->
                _state.update { it.copy(isLoading = false, player = data) }
            }.onFailure {
                //TODO add Timber for logging
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}

data class PlayerDetailState(
    val isLoading: Boolean = false,
    val player: Player? = null,
)