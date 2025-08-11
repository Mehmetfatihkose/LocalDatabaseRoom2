package com.mehmetfatihkose.localdatabaseroom2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mehmetfatihkose.localdatabaseroom2.ui.components.SyncStatusBar
import com.mehmetfatihkose.localdatabaseroom2.ui.components.UserList
import com.mehmetfatihkose.localdatabaseroom2.viewmodel.OfflineDataViewModel

/**
 * Yerel veriler ekranı
 * Telefonda saklanan kullanıcı verilerini gösterir
 * Senkronizasyon ve önbellek yönetimi yapar
 */
@Composable
fun OfflineDataScreen(
    modifier: Modifier = Modifier
) {
    // Yerel veritabanında saklanan sahte kullanıcı verileri
    val users = listOf(
        mapOf("name" to "Ali Veli", "email" to "ali@example.com", "age" to 28),
        mapOf("name" to "Ayşe Fatma", "email" to "ayse@example.com", "age" to 32)
    )
    val isLoading = false // Yükleme durumu
    val errorMessage: String? = null // Hata mesajı
    val lastSyncTime = System.currentTimeMillis() // Son senkronizasyon zamanı

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Yerel Veriler",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        SyncStatusBar(
            lastSyncTime = lastSyncTime,
            isLoading = isLoading,
            onSyncClick = { 
                // Senkronizasyon simülasyonu - Çevrimiçi verilerle eşleştir
            },
            onClearCacheClick = { 
                // Önbellek temizleme simülasyonu - Yerel verileri sil
            },
            modifier = Modifier.padding(bottom = 16.dp)
        )

        errorMessage?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
            ) {
                Text(
                    text = error,
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(
            "Kaydedilen Kullanıcılar (${users.size})",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        UserList(
            users = users,
            isOnline = false,
            modifier = Modifier.fillMaxSize()
        )
    }
}