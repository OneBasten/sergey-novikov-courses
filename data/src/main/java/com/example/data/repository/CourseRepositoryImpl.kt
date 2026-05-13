package com.example.data.repository

import com.example.data.local.CourseDao
import com.example.data.local.LocalCourse
import com.example.data.remote.CourseApi
import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CourseRepositoryImpl @Inject constructor(
    private val api: CourseApi,
    private val dao: CourseDao
) : CourseRepository {

    override fun getCourses(): Flow<List<Course>> {
        return flow {
            val response = api.getCourses()
            emit(response.courses.map { it.toDomain() })
        }.combine(dao.getAllFavorites().map { it.map { f -> f.id }.toSet() }) { courses, favIds ->
            courses.map { course ->
                course.copy(hasLike = favIds.contains(course.id))
            }
        }
    }

    override fun getFavorites(): Flow<List<Course>> {
        return dao.getAllFavorites().map { list ->
            list.map { it.toDomain(hasLike = true) }
        }
    }

    override suspend fun toggleFavorite(courseId: Int) {
        if (dao.isFavorite(courseId)) {
            dao.removeFavorite(courseId)
        }
    }

    override suspend fun isFavorite(courseId: Int): Boolean {
        return dao.isFavorite(courseId)
    }

    suspend fun addFavorite(course: Course) {
        dao.insertFavorite(
            LocalCourse(
                id = course.id,
                title = course.title,
                text = course.text,
                price = course.price,
                rate = course.rate,
                startDate = course.startDate,
                publishDate = course.publishDate
            )
        )
    }

    suspend fun removeFavorite(courseId: Int) {
        dao.removeFavorite(courseId)
    }

    private fun com.example.data.remote.RemoteCourse.toDomain(): Course {
        return Course(
            id = id,
            title = title,
            text = text,
            price = price,
            rate = rate,
            startDate = startDate,
            hasLike = hasLike,
            publishDate = publishDate
        )
    }

    private fun LocalCourse.toDomain(hasLike: Boolean): Course {
        return Course(
            id = id,
            title = title,
            text = text,
            price = price,
            rate = rate,
            startDate = startDate,
            hasLike = hasLike,
            publishDate = publishDate
        )
    }
}