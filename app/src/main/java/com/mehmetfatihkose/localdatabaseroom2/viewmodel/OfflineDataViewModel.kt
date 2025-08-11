package com.mehmetfatihkose.localdatabaseroom2.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.mehmetfatihkose.localdatabaseroom2.data.local.UserEntity
import com.mehmetfatihkose.localdatabaseroom2.data.repository.UserRepository
import com.mehmetfatihkose.localdatabaseroom2.worker.SyncWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OfflineDataViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val application: Application
) : ViewModel() {

    // UI State management
    private val _users = MutableStateFlow<List<UserEntity>>(emptyList())
    val users: StateFlow<List<UserEntity>> = _users.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _lastSyncTime = MutableStateFlow<Long?>(null)
    val lastSyncTime: StateFlow<Long?> = _lastSyncTime.asStateFlow()

    init {
        loadCachedUsers()
    }
    
    private fun insertSampleData() {
        viewModelScope.launch {
            try {
                userRepository.insertSampleData()
            } catch (e: Exception) {
                _errorMessage.value = "Sample data yüklenemedi: ${e.message}"
            }
        }
    }

    // Load cached users from local database
    private fun loadCachedUsers() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                userRepository.getAllUsers().collect { userList ->
                    _users.value = userList
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _errorMessage.value = "Cached veriler yüklenemedi: ${e.message}"
                _isLoading.value = false
            }
        }
    }

    // Sync data using WorkManager for background processing
    fun syncData() {
        try {
            val workRequest = OneTimeWorkRequestBuilder<SyncWorker>().build()
            WorkManager.getInstance(application).enqueue(workRequest)
            _lastSyncTime.value = System.currentTimeMillis()
            _errorMessage.value = null
        } catch (e: Exception) {
            _errorMessage.value = "Sync başlatılamıyor: ${e.message}"
        }
    }

    // Clear all cached data from local database
    fun clearCache() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null
                userRepository.clearAllUsers()
            } catch (e: Exception) {
                _errorMessage.value = "Cache temizleme başarısız: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun getLastSyncTime(): Long? {
        return _lastSyncTime.value
    }
}