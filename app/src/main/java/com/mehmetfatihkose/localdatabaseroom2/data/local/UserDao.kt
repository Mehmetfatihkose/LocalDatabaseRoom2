package com.mehmetfatihkose.localdatabaseroom2.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * Kullanıcı veritabanı erişim nesnesi (DAO)
 * Kullanıcı tablosu için CRUD işlemlerini tanımlar
 */
@Dao
interface UserDao {
    @Query("SELECT * FROM users") // Tüm kullanıcıları getir
    fun getAllUsers(): Flow<List<UserEntity>>
    
    @Query("SELECT * FROM users WHERE id = :id") // ID'ye göre kullanıcı getir
    suspend fun getUserById(id: Int): UserEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE) // Tek kullanıcı ekle/güncelle
    suspend fun insertUser(user: UserEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE) // Çoklu kullanıcı ekle/güncelle
    suspend fun insertUsers(users: List<UserEntity>)
    
    @Delete // Kullanıcı sil
    suspend fun deleteUser(user: UserEntity)
    
    @Query("DELETE FROM users") // Tüm kullanıcıları sil
    suspend fun deleteAllUsers()
}