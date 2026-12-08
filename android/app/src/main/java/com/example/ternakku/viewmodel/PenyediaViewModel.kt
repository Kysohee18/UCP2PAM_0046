package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.repositori.RepositoryTernak

object PenyediaViewModel {
    fun login(repo: RepositoryTernak): ViewModelProvider.Factory = viewModelFactory {
        initializer { LoginViewModel(repo) }
    }

    fun katalog(
        repo: RepositoryTernak,
        token: String,
        sesiBerakhir: () -> Unit,
    ): ViewModelProvider.Factory = viewModelFactory {
        initializer { KatalogViewModel(repo, token, sesiBerakhir) }
    }
}
