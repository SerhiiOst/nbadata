package com.serhii.nbadata.app.di

import com.serhii.nbadata.app.ui.playerdetail.PlayerDetailViewModel
import com.serhii.nbadata.app.ui.playerlist.PlayerListViewModel
import com.serhii.nbadata.app.ui.teamdetail.TeamDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { PlayerListViewModel(get()) }
    viewModel { PlayerDetailViewModel(get()) }
    viewModel { TeamDetailViewModel(get(), get()) }
}