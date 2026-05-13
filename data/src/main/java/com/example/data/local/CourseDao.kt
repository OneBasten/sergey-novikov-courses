package com.example.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): Flow<List<LocalCourse>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(course: LocalCourse)

    @Query("DELETE FROM favorites WHERE id = :courseId")
    suspend fun removeFavorite(courseId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :courseId)")
    suspend fun isFavorite(courseId: Int): Boolean
}