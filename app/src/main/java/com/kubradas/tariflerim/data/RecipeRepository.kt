package com.kubradas.tariflerim.data

class RecipeRepository(private val dao: RecipeDao) {
    suspend fun add(recipe: RecipeEntity) = dao.insert(recipe)

    suspend fun get(id: Long) = dao.getById(id)

    suspend fun update(recipe: RecipeEntity) = dao.update(recipe)

    suspend fun delete(recipe: RecipeEntity) = dao.delete(recipe)

    suspend fun byCategory(category: Category) = dao.getByCategory(category.name)

    suspend fun search(q: String) = dao.searchByTitle(q)
}