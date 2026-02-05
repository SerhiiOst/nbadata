package com.serhii.nbadata.core.di

import com.serhii.nbadata.core.data.remote.api.NbaDataApi
import com.serhii.nbadata.core.data.remote.interceptor.AuthInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single {
        AuthInterceptor(
            apiKey = "91315c68-e279-4dbe-ac00-53a3c068be9c"
        )
    }

    single {
        HttpLoggingInterceptor().apply {
                HttpLoggingInterceptor.Level.BASIC
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<AuthInterceptor>())
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://api.balldontlie.io/v1/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<NbaDataApi> {
        get<Retrofit>().create(NbaDataApi::class.java)
    }
}