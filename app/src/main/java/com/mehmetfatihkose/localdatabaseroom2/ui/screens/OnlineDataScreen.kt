package com.mehmetfatihkose.localdatabaseroom2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mehmetfatihkose.localdatabaseroom2.ui.components.UserList
import com.mehmetfatihkose.localdatabaseroom2.viewmodel.OnlineDataViewModel

/**
 * Çevrimiçi veriler ekranı
 * İnternetten gelen kullanıcı verilerini gösterir
 */
@Composable
fun OnlineDataScreen(
    modifier: Modifier = Modifier
) {
    // Sahte kullanıcı verileri (normalde API'den gelir)
    val users = listOf(
        mapOf("name" to "Ahmet Yılmaz", "email" to "ahmet@ornek.com", "age" to 25),
        mapOf("name" to "Zeynep Kaya", "email" to "zeynep@ornek.com", "age" to 30)
    )
    val isLoading = false // Yükleme durumu
    val errorMessage: String? = null // Hata mesajı

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Çevrimiçi Veriler",
                style = MaterialTheme.typography.headlineSmall
            )
            
            IconButton(onClick = { }) {
                Text("🔄")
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
            Spacer(modifier = Modifier.height(16.dp))
        }

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Text(
                "Çevrimiçi Kullanıcılar (${users.size})",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            UserList(
                users = users,
                isOnline = true,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}