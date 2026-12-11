package com.abhi41.anime.di

import com.abhi41.anime.utils.AppDispatcher
import com.abhi41.anime.utils.DispatcherProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DispatcherModuleUsingBind {

    @Binds
    @Singleton
    abstract fun provideDispatcher(
        appDispatcher: AppDispatcher
    ): DispatcherProvider
}