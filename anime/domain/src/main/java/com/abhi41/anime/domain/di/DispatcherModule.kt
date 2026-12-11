package com.abhi41.anime.domain.di

import com.abhi41.anime.utils.AppDispatcher
import com.abhi41.anime.utils.DispatcherProvider
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/*
@Module
@InstallIn(SingletonComponent::class)
object DispatcherModule {

    @Provides
    @Singleton
    fun provideDispatchers(): DispatcherProvider{
        return AppDispatcher()
    }

}*/
