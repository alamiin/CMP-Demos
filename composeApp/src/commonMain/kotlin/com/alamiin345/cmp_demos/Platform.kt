package com.alamiin345.cmp_demos

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform