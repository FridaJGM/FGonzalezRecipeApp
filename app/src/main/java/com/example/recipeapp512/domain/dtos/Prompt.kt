package com.example.recipeapp512.domain.dtos

import com.example.recipeapp512.domain.models.Recipe
import kotlinx.serialization.Serializable

@Serializable
data class Prompt(
    val ingredients: String
)
