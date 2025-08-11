package com.mehmetfatihkose.localdatabaseroom2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mehmetfatihkose.localdatabaseroom2.viewmodel.OnlineDataViewModel

/**
 * Profil ekranı
 * Kullanıcı profil bilgilerini gösterir
 * Manuel veri yükleme özelliği vardır
 */
@Composable
fun ProfileScreen() {
    // Kullanıcı listesi - başlangıçta boş
    var users by remember { mutableStateOf(emptyList<Map<String, Any>>()) }
    // Yükleme durumu - buton basıldığında true olur
    var isLoading by remember { mutableStateOf(false) }
    val errorMessage: String? = null // Hata mesajı (kullanılmıyor)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Çevrimiçi Kullanıcılar", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { 
                isLoading = true // Yükleme başlat
                // Sahte yükleme simülasyonu - normalde API çağrısı yapılır
                users = listOf(
                    mapOf("name" to "Mehmet Demir", "email" to "mehmet@ornek.com", "age" to 27),
                    mapOf("name" to "Elif Yıldız", "email" to "elif@ornek.com", "age" to 29)
                )
                isLoading = false // Yükleme tamamlandı
            }) {
                Text("Yükle")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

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
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn {
                if (users.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text("Veri yok - Yükle butonuna basın", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                } else {
                    items(users) { user ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(user["name"] as String, style = MaterialTheme.typography.titleMedium)
                                Text(user["email"] as String, style = MaterialTheme.typography.bodyMedium)
                                Text("Yaş: ${user["age"]}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}