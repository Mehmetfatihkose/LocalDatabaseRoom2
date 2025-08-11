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

@Composable
fun UserList(
    users: List<Any>,
    isOnline: Boolean = false,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(users) { user ->
            val (name, email, age) = when (user) {
                is UserEntity -> Triple(user.name, user.email, user.age)
                is UserDto -> Triple(user.name, user.email, user.age)
                is Map<*, *> -> Triple(
                    user["name"] as? String ?: "Bilinmiyor",
                    user["email"] as? String ?: "Bilinmiyor",
                    user["age"] as? Int ?: 0
                )
                else -> Triple("Bilinmiyor", "Bilinmiyor", 0)
            }
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = if (isOnline) 
                    CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                else CardDefaults.cardColors()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(name, style = MaterialTheme.typography.titleMedium)
                    Text(email, style = MaterialTheme.typography.bodyMedium)
                    Text("Yaş: $age", style = MaterialTheme.typography.bodySmall)
                    if (isOnline) {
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