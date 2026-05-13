package com.example.data.di

import com.example.data.local.CourseDatabase
import com.example.data.remote.CourseApi
import com.example.data.remote.MockInterceptor
import com.example.data.repository.CourseRepositoryImpl
import com.example.domain.repository.CourseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(MockInterceptor())
            .build()
    }

    @Provides
    @Singleton
    fun provideCourseApi(okHttpClient: OkHttpClient): CourseApi {
        return Retrofit.Builder()
            .baseUrl("http://localhost/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(CourseApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(application: android.app.Application): CourseDatabase {
        return androidx.room.Room.databaseBuilder(
            application,
            CourseDatabase::class.java,
            "courses.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCourseDao(db: CourseDatabase) = db.courseDao()

    @Provides
    @Singleton
    fun provideCourseRepository(
        api: CourseApi,
        dao: com.example.data.local.CourseDao
    ): CourseRepository {
        return CourseRepositoryImpl(api, dao)
    }
}