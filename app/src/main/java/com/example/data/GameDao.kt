package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    @Query("SELECT * FROM categories ORDER BY id ASC")
    fun getAllCategories(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories")
    suspend fun getAllCategoriesList(): List<CategoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: CategoryEntity): Long

    @androidx.room.Update
    suspend fun updateCategory(category: CategoryEntity)

    @Delete
    suspend fun deleteCategory(category: CategoryEntity)

    @Query("SELECT * FROM word_pairs WHERE categoryId = :categoryId")
    fun getWordPairsForCategory(categoryId: Int): Flow<List<WordPairEntity>>

    @Query("SELECT * FROM word_pairs WHERE categoryId = :categoryId")
    suspend fun getWordPairsForCategoryList(categoryId: Int): List<WordPairEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWordPair(wordPair: WordPairEntity)

    @Delete
    suspend fun deleteWordPair(wordPair: WordPairEntity)

    @Query("SELECT COUNT(*) FROM categories")
    suspend fun getCategoryCount(): Int
}
