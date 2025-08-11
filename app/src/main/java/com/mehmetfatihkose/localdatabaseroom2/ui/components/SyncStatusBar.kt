package com.mehmetfatihkose.localdatabaseroom2.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

/**
 * Senkronizasyon durum çubuğu bileşeni
 * Son senkronizasyon zamanını gösterir ve senkronizasyon butonları sağlar
 */
@Composable
fun SyncStatusBar(
    lastSyncTime: Long?, // Son senkronizasyon zamanı
    isLoading: Boolean, // Yükleme durumu
    onSyncClick: () -> Unit, // Senkronize et butonu callback
    onClearCacheClick: () -> Unit, // Önbellek temizle butonu callback
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Son Sync:",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        lastSyncTime?.let {
                            SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(it))
                        } ?: "Henüz sync yapılmadı",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onSyncClick,
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Senkronize Et")
                }
                
                OutlinedButton(
                    onClick = onClearCacheClick,
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Önbelleği Temizle")
                }
            }
        }
    }
}