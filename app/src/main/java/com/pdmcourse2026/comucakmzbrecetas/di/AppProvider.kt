package com.pdmcourse2026.comucakmzbrecetas.di

import com.pdmcourse2026.comucakmzbrecetas.data.repository.RecipeRepository
import com.pdmcourse2026.comucakmzbrecetas.data.repository.RecipeRepositoryImpl

interface AppProvider {
    val recipeRepository: RecipeRepository
}

class AppProviderImpl : AppProvider {
    override val recipeRepository: RecipeRepository by lazy {
        RecipeRepositoryImpl()
    }
}