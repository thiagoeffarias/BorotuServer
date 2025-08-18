package com.boruto.plugins

import com.boruto.route.getAllHeroes
import com.boruto.route.root
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        root()
        getAllHeroes()
    }
}
