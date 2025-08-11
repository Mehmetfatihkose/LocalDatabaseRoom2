package com.mehmetfatihkose.localdatabaseroom2.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Ana veritabanı sınıfı
 * Room veritabanının yapılandırılması ve DAO'lara erişim sağlar
 */
@Database(
    entities = [UserEntity::class, CacheEntity::class], // Veritabanı tabloları
    version = 1, // Veritabanı sürümü
    exportSchema = false // Şema dışa aktarılmasın
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao // Kullanıcı DAO'su
    abstract fun cacheDao(): CacheDao // Önbellek DAO'su
}