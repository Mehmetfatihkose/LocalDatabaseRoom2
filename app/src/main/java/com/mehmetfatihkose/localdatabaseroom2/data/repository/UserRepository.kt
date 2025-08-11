package com.mehmetfatihkose.localdatabaseroom2.data.repository

import com.mehmetfatihkose.localdatabaseroom2.data.local.UserDao
import com.mehmetfatihkose.localdatabaseroom2.data.local.UserEntity
import com.mehmetfatihkose.localdatabaseroom2.data.remote.ApiService
import com.mehmetfatihkose.localdatabaseroom2.utils.NetworkManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val apiService: ApiService,
    private val networkManager: NetworkManager
) {
    fun getAllUsers(): Flow<List<UserEntity>> = userDao.getAllUsers()
    
    suspend fun getUserById(id: Int): UserEntity? = userDao.getUserById(id)
    
    suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)
    
    suspend fun insertUsers(users: List<UserEntity>) = userDao.insertUsers(users)
    
    suspend fun deleteUser(user: UserEntity) = userDao.deleteUser(user)
    
    suspend fun deleteAllUsers() = userDao.deleteAllUsers()
    
    suspend fun clearAllUsers() = userDao.deleteAllUsers()
    
    // Online data sync with error handling
    suspend fun syncOnlineData(): Result<List<UserEntity>> {
        return try {
            if (!networkManager.isNetworkAvailable()) {
                return Result.failure(Exception("İnternet bağlantısı yok"))
            }
            
            val response = apiService.getUsers()
            if (response.isSuccessful) {
                val users = response.body()?.map { dto ->
                    UserEntity(name = dto.name, email = dto.email, age = dto.age)
                } ?: emptyList()
                insertUsers(users)
                Result.success(users)
            } else {
                Result.failure(Exception("API Hatası: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // Fetch users from API
    suspend fun fetchUsersFromApi(): List<com.mehmetfatihkose.localdatabaseroom2.data.remote.dto.UserDto> {
        return try {
            val response = apiService.getUsers()
            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    // Save users to cache
    suspend fun saveUsersToCache(users: List<com.mehmetfatihkose.localdatabaseroom2.data.remote.dto.UserDto>) {
        val entities = users.map { dto ->
            UserEntity(name = dto.name, email = dto.email, age = dto.age)
        }
        insertUsers(entities)
    }
    
    // Sample data for testing
    suspend fun insertSampleData() {
        try {
            val count = userDao.getAllUsers()
            // Sadece boşsa sample data ekle
        } catch (e: Exception) {
            // Ignore
        }
    }
}