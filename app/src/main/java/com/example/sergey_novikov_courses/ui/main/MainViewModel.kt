package com.example.sergey_novikov_courses.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.CourseRepositoryImpl
import com.example.domain.model.Course
import com.example.domain.usecase.GetCoursesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val repository: com.example.domain.repository.CourseRepository
) : ViewModel() {

    private val _sortEnabled = MutableStateFlow(false)

    val courses: StateFlow<List<Course>> = _sortEnabled
        .flatMapLatest { sort ->
            getCoursesUseCase(sort)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleSort() {
        _sortEnabled.update { !it }
    }

    fun toggleFavorite(course: Course) {
        viewModelScope.launch {
            val repo = repository as? CourseRepositoryImpl ?: return@launch
            if (course.hasLike) {
                repo.removeFavorite(course.id)
            } else {
                repo.addFavorite(course)
            }
        }
    }
}