package com.pdmcourse2026.comucakmzbrecetas.data.repository

import com.pdmcourse2026.comucakmzbrecetas.data.model.Recipe

interface RecipeRepository {
    suspend fun getRecipes(): Result<List<Recipe>>
}