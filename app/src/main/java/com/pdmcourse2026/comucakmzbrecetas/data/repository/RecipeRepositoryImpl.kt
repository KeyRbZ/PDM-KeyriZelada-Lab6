package com.pdmcourse2026.comucakmzbrecetas.data.repository

import com.pdmcourse2026.comucakmzbrecetas.data.api.KtorClient
import com.pdmcourse2026.comucakmzbrecetas.data.api.MealResponseDto
import com.pdmcourse2026.comucakmzbrecetas.data.api.toModel
import com.pdmcourse2026.comucakmzbrecetas.data.model.Recipe
import io.ktor.client.call.body
import io.ktor.client.request.get

class RecipeRepositoryImpl : RecipeRepository {
    override suspend fun getRecipes(): Result<List<Recipe>> {
        return try {
            val response = KtorClient.client
                .get("https://www.themealdb.com/api/json/v1/1/search.php?s=")
                .body<MealResponseDto>()

            val recipeList = response.meals?.map { it.toModel() } ?: emptyList()
            Result.success(recipeList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}