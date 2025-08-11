package com.mehmetfatihkose.localdatabaseroom2.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Önbellek veritabanı entity sınıfı
 * Geçici verileri saklamak için kullanılır
 */
@Entity(tableName = "cache")
data class CacheEntity(
    @PrimaryKey // Birincil anahtar
    val key: String, // Önbellek anahtarı
    val value: String, // Önbellek değeri
    val timestamp: Long = System.currentTimeMillis() // Oluşturulma zamanı
)