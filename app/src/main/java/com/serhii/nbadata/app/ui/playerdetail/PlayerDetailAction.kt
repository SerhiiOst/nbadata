package com.serhii.nbadata.app.ui.playerdetail

sealed interface PlayerDetailAction {
    data class OnTeamClick(val teamId: Int) : PlayerDetailAction
}