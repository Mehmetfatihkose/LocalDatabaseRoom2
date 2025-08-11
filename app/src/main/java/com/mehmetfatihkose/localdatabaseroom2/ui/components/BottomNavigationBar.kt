package com.mehmetfatihkose.localdatabaseroom2.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/**
 * Alt navigasyon çubuğu bileşeni
 * Uygulamanın ana sayfaları arasında geçiş sağlar
 */
@Composable
fun BottomNavigationBar(
    currentRoute: String, // Mevcut aktif sayfa
    onNavigate: (String) -> Unit // Sayfa değiştirme callback fonksiyonu
) {
    NavigationBar {
        // Tüm navigasyon öğelerini döngüyle oluştur
        NavigationItem.values().forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) }, // İkon
                label = { Text(item.title) }, // Başlık
                selected = currentRoute == item.route, // Seçili mi kontrolü
                onClick = { onNavigate(item.route) } // Tıklandığında sayfa değiştir
            )
        }
    }
}