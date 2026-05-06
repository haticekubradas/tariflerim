package com.kubradas.tariflerim.data



import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryName: String, // Category.name saklayacağız
    val title: String,
    val ingredients: String,
    val instructions: String,
    val prepMinutes: Int?,
    val cookMinutes: Int?
)