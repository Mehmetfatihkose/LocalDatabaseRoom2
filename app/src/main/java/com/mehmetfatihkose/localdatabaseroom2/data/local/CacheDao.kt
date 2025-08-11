package com.mehmetfatihkose.localdatabaseroom2.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CacheDao {
    @Query("SELECT * FROM cache")
    fun getAllCache(): Flow<List<CacheEntity>>
    
    @Query("SELECT * FROM cache WHERE key = :key")
    suspend fun getCacheByKey(key: String): CacheEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCache(cache: CacheEntity)
    
    @Delete
    suspend fun deleteCache(cache: CacheEntity)
    
    @Query("DELETE FROM cache WHERE timestamp < :expireTime")
    suspend fun deleteExpiredCache(expireTime: Long)
    
    @Query("DELETE FROM cache")
    suspend fun deleteAllCache()
}