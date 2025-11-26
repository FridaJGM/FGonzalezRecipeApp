package com.example.recipeapp512.domain.dtos

import com.example.recipeapp512.domain.dtos.RecipeDTO
import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val message : String,
    val isLogged : Boolean,
    val userId : Int
)
