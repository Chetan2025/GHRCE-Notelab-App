package com.example.ghrce.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ghrce.repository.FileRepository

class StudyMaterialViewModelFactory(private val repository: FileRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(StudyMaterialViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StudyMaterialViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}