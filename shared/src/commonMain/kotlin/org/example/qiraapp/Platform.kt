package org.example.qiraapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform