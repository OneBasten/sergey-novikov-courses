package com.example.domain.repository

import com.example.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun getCourses(): Flow<List<Course>>
    fun getFavorites(): Flow<List<Course>>
    suspend fun toggleFavorite(courseId: Int)
    suspend fun isFavorite(courseId: Int): Boolean
}