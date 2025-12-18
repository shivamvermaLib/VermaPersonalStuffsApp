package com.app.vermapersonalstuffsapp.di

import com.app.vermapersonalstuffsapp.data.repository.AuthRepositoryImpl
import com.app.vermapersonalstuffsapp.data.repository.FilesRepositoryImpl
import com.app.vermapersonalstuffsapp.domain.repository.AuthRepository
import com.app.vermapersonalstuffsapp.domain.repository.FilesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindFilesRepository(impl: FilesRepositoryImpl): FilesRepository
}
