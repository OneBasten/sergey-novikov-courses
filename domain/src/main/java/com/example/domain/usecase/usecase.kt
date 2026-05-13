package com.example.domain.usecase

import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetCoursesUseCase(
    private val repository: CourseRepository
) {
    operator fun invoke(sortByPublishDateDesc: Boolean = false): Flow<List<Course>> {
        return repository.getCourses().map { courses ->
            if (sortByPublishDateDesc) {
                courses.sortedByDescending { it.publishDate }
            } else {
                courses
            }
        }
    }
}