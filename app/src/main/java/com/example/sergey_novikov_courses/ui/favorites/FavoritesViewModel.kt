package com.example.sergey_novikov_courses.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.CourseRepositoryImpl
import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel() {

    val favorites: StateFlow<List<Course>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun removeFavorite(course: Course) {
        viewModelScope.launch {
            val repo = repository as? CourseRepositoryImpl ?: return@launch
            repo.removeFavorite(course.id)
        }
    }
}