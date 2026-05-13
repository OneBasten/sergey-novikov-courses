package com.example.data.remote

import retrofit2.http.GET

interface CourseApi {
    @GET("courses")
    suspend fun getCourses(): CoursesResponse
}