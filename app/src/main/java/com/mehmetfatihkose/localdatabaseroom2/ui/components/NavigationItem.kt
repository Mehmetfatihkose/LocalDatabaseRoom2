package com.mehmetfatihkose.localdatabaseroom2.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Navigasyon öğeleri enum sınıfı
 * Her navigasyon öğesi için başlık, ikon ve route bilgisi tutar
 */
enum class NavigationItem(
    val title: String, // Görünen başlık
    val icon: ImageVector, // Görünen ikon
    val route: String // Sayfa route'u
) {
    HOME("Ana Sayfa", Icons.Default.Home, "home"), // Ana sayfa
    ONLINE("Çevrimiçi", Icons.Default.Refresh, "online"), // Çevrimiçi veriler
    OFFLINE("Yerel", Icons.AutoMirrored.Filled.List, "offline"), // Yerel veriler
    PROFILE("Profil", Icons.Default.Person, "profile"), // Kullanıcı profili
    SETTINGS("Ayarlar", Icons.Default.Settings, "settings") // Uygulama ayarları
}