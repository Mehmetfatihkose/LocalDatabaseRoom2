package com.mehmetfatihkose.localdatabaseroom2.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Kullanıcı veritabanı entity sınıfı
 * Room veritabanında "users" tablosunu temsil eder
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) // Otomatik artan birincil anahtar
    val id: Int = 0, // Kullanıcı ID'si
    val name: String, // Kullanıcı adı
    val email: String, // E-posta adresi
    val age: Int // Yaş
)