package com.serhii.nbadata.app.ui.teamdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.model.Team
import com.serhii.nbadata.core.domain.repository.PlayerRepository
import com.serhii.nbadata.core.domain.repository.TeamRepository
import com.serhii.nbadata.core.util.PaginationConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.plus

class TeamDetailViewModel(
    private val playerRepository: PlayerRepository,
    private val teamRepository: TeamRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(TeamDetailState())
    val state: StateFlow<TeamDetailState> = _state.asStateFlow()

    private var currentCursor = 0

    fun loadTeamDetail(teamId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, teamPlayers = emptyList()) }
            val result = teamRepository.getTeam(teamId)

            result.onSuccess { data ->
                _state.update { it.copy(isLoading = false, team = data, initialDataLoaded = true) }
            }.onFailure {
                //TODO add Timber for logging
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun loadTeamPlayers(teamId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val result = playerRepository.getPlayersByTeam(teamId, currentCursor)

            result.onSuccess { data ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        teamPlayers = it.teamPlayers + data,
                        isLastItemLoaded = data.size < PaginationConfig.ITEMS_PER_PAGE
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

data class TeamDetailState(
    val isLoading: Boolean = false,
    val team: Team? = null,
    val teamPlayers: List<Player> = emptyList(),
    val isLastItemLoaded: Boolean = false,
    val initialDataLoaded: Boolean = false,
)