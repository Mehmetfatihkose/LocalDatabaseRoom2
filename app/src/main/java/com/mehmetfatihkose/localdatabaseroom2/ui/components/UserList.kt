package com.mehmetfatihkose.localdatabaseroom2.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mehmetfatihkose.localdatabaseroom2.data.local.UserEntity
import com.mehmetfatihkose.localdatabaseroom2.data.remote.dto.UserDto

/**
 * Kullanıcı listesi bileşeni
 * Kullanıcı verilerini liste halinde gösterir
 * Online/offline durumuna göre farklı görünüm
 */
@Composable
fun UserList(
    users: List<Any>, // Kullanıcı listesi (farklı tipte olabilir)
    isOnline: Boolean = false, // Online durumu - görünümü etkiler
    modifier: Modifier = Modifier
) {
    // Kaydırılabilir liste
    LazyColumn(modifier = modifier) {
        // Her kullanıcı için kart oluştur
        items(users) { user ->
            // Kullanıcı tipine göre veri çıkar
            val (name, email, age) = when (user) {
                is UserEntity -> Triple(user.name, user.email, user.age) // Room entity
                is UserDto -> Triple(user.name, user.email, user.age) // API response
                is Map<*, *> -> Triple( // Sahte veri map'i
                    user["name"] as? String ?: "Bilinmiyor",
                    user["email"] as? String ?: "Bilinmiyor",
                    user["age"] as? Int ?: 0
                )
                else -> Triple("Bilinmiyor", "Bilinmiyor", 0) // Bilinmeyen tip
            }
            
            // Kullanıcı bilgi kartı
            Card(
                modifier = Modifier
                    .fillMaxWidth() // Tüm genişliği kapla
                    .padding(vertical = 4.dp), // Dikey boşluk
                colors = if (isOnline) 
                    CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer) // Online ise farklı renk
                else CardDefaults.cardColors() // Normal renk
            ) {
                Column(
                    modifier = Modifier.padding(16.dp) // İç boşluk
                ) {
                    Text(name, style = MaterialTheme.typography.titleMedium) // Kullanıcı adı
                    Text(email, style = MaterialTheme.typography.bodyMedium) // E-posta
                    Text("Yaş: $age", style = MaterialTheme.typography.bodySmall) // Yaş
                    if (isOnline) {
                        // Online durumu göstergesi
                        Text(
                            "🟢 Çevrimiçi", 
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}