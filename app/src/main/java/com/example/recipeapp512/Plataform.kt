package com.example.recipeapp512

interface Platform {
    val name: String
}

external fun getPlatform(): Platform