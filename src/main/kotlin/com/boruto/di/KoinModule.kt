package com.boruto.di

import com.boruto.repository.HeroRepository
import com.boruto.repository.HeroRepositoryImpl
import org.koin.dsl.module

val koinModule = module {
    single<HeroRepository> {
        HeroRepositoryImpl()
    }
}