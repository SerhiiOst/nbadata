package com.serhii.nbadata.app.ui.core

sealed interface PlayerListAction {
    object OnScrollToBottom: PlayerListAction
    data class OnPlayerClick(val playerId: Int): PlayerListAction
}