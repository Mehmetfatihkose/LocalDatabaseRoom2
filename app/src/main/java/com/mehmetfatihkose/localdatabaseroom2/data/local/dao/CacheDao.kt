package com.mehmetfatihkose.localdatabaseroom2.data.local.dao

import androidx.room.*
import com.mehmetfatihkose.localdatabaseroom2.data.local.entities.CacheEntity

@Dao
interface CacheDao {
    @Query("SELECT * FROM cache WHERE key = :key")
    suspend fun getCacheByKey(key: String): CacheEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCache(cache: CacheEntity)
    
    @Query("DELETE FROM cache WHERE key = :key")
    suspend fun deleteCacheByKey(key: String)
    
    @Query("DELETE FROM cache WHERE timestamp < :expireTime")
    suspend fun deleteExpiredCache(expireTime: Long)
    
    @Query("DELETE FROM cache")
    suspend fun deleteAllCache()
}