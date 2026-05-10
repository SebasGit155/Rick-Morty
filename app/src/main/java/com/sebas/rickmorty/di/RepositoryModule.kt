package com.sebas.rickmorty.di

import com.sebas.rickmorty.data.repository.CharacterRepositoryImpl
import com.sebas.rickmorty.domain.repository.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    //inyección, cuando se pide el repository se usa characterRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindCharacterRepository(
        characterRepositoryImpl: CharacterRepositoryImpl
    ): CharacterRepository
}