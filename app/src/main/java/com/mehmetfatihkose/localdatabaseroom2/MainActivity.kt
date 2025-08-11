package com.mehmetfatihkose.localdatabaseroom2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.mehmetfatihkose.localdatabaseroom2.ui.components.BottomNavigationBar
import com.mehmetfatihkose.localdatabaseroom2.ui.screens.*
import com.mehmetfatihkose.localdatabaseroom2.ui.theme.LocalDataBaseRoom2Theme
/**
 * Ana Activity sınıfı - Uygulamanın giriş noktası
 * Compose UI'ı başlatır ve ana ekranı gösterir
 */
class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Tam ekran mod
        
        setContent {
            MainScreen() // Ana ekranı başlat
        }
    }
}

/**
 * Ana ekran bileşeni - Tüm uygulama içeriğini yönetir
 * Navigation ve tema durumunu tutar
 */
@Composable
fun MainScreen() {
    // Mevcut sayfa durumu (home, online, offline, profile, settings)
    var currentRoute by remember { mutableStateOf("home") }
    // Dark tema durumu
    var isDarkTheme by remember { mutableStateOf(false) }
    
    // Tema wrapper - tüm uygulamayı sarar
    LocalDataBaseRoom2Theme(darkTheme = isDarkTheme) {
        // Ana layout yapısı - alt navigasyon çubuğu ile
        Scaffold(
        bottomBar = {
            // Alt navigasyon çubuğu
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route -> currentRoute = route } // Sayfa değiştirme
            )
        }
    ) { paddingValues ->
        // İçerik alanı
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Mevcut route'a göre ekran göster
            when (currentRoute) {
                "home" -> HomeScreen() // Ana sayfa
                "online" -> OnlineDataScreen() // Çevrimiçi veriler
                "offline" -> OfflineDataScreen() // Yerel veriler
                "profile" -> ProfileScreen() // Profil
                "settings" -> SettingsScreen( // Ayarlar
                    isDarkTheme = isDarkTheme,
                    onThemeChange = { isDarkTheme = it } // Tema değiştirme callback
                )
            }
        }
    }
    }
}