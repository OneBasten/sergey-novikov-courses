package com.example.sergey_novikov_courses.di

import com.example.domain.usecase.GetCoursesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGetCoursesUseCase(
        repository: com.example.domain.repository.CourseRepository
    ): GetCoursesUseCase {
        return GetCoursesUseCase(repository)
    }
}