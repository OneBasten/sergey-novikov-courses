package com.example.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [LocalCourse::class], version = 1, exportSchema = false)
abstract class CourseDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao
}