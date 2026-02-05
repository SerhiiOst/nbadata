package com.serhii.nbadata.core.di

import com.serhii.nbadata.core.data.repository.PlayerRepositoryImpl
import com.serhii.nbadata.core.data.repository.TeamRepositoryImpl
import com.serhii.nbadata.core.domain.repository.PlayerRepository
import com.serhii.nbadata.core.domain.repository.TeamRepository
import org.koin.dsl.module

val dataModule = module {
    single<PlayerRepository> {
        PlayerRepositoryImpl(get())
    }
    single<TeamRepository> {
        TeamRepositoryImpl(get())
    }
}