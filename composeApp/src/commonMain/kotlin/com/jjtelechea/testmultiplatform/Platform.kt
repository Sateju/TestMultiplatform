package com.jjtelechea.testmultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform