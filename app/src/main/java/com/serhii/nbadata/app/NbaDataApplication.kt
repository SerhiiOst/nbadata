package com.serhii.nbadata.app

import android.app.Application
import com.serhii.nbadata.app.di.viewModelModule
import com.serhii.nbadata.core.di.dataModule
import com.serhii.nbadata.core.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class NbaDataApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@NbaDataApplication)
            modules(
                networkModule,
                dataModule,
                viewModelModule
            )
        }
    }
}