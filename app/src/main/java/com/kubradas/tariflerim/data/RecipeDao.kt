package com.kubradas.tariflerim.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface RecipeDao {
    @Insert
    suspend fun insert(recipe: RecipeEntity)

    @Update
    suspend fun update(recipe: RecipeEntity)

    @Delete
    suspend fun delete(recipe: RecipeEntity)

    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): RecipeEntity?

    @Query("SELECT * FROM recipes WHERE categoryName = :categoryName ORDER BY id DESC")
    suspend fun getByCategory(categoryName: String): List<RecipeEntity>

    @Query("SELECT * FROM recipes WHERE title LIKE '%' || :q || '%' ORDER BY id DESC")
    suspend fun searchByTitle(q: String): List<RecipeEntity>
}