package com.boruto

import com.boruto.plugins.configKoin
import com.boruto.plugins.configureDefaultHeaders
import com.boruto.plugins.configureMonitoring
import com.boruto.plugins.configureRouting
import com.boruto.plugins.configureSerialization
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configKoin()
    configureSerialization()
    configureMonitoring()
    configureRouting()
    configureDefaultHeaders()
}
