package com.boruto.plugins

import com.boruto.di.koinModule
import io.ktor.server.application.*
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configKoin() {
    install(Koin) {
        slf4jLogger()
        modules(koinModule)
    }
}