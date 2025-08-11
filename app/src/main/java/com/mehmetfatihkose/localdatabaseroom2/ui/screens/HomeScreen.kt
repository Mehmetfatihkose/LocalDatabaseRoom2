package com.mehmetfatihkose.localdatabaseroom2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Ana sayfa ekranı
 * Kullanıcıyı karşılayan hoşgeldin mesajı gösterir
 * Uygulamanın özelliklerini listeler
 */
@Composable
fun HomeScreen() {
    // Dikey sıralanmış layout - ortalanmış
    Column(
        modifier = Modifier
            .fillMaxSize() // Tüm ekranı kapla
            .padding(16.dp), // Kenarlardan 16dp boşluk
        horizontalAlignment = Alignment.CenterHorizontally, // Yatay olarak ortala
        verticalArrangement = Arrangement.Center // Dikey olarak ortala
    ) {
        // Ana başlık
        Text(
            text = "Room Database Demo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp)) // Boşluk
        
        // Açıklama metni
        Text(
            text = "Bu uygulama Room Database ile online ve offline veri yönetimini gösterir.",
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Özellikler kartı
        Card(
            modifier = Modifier.fillMaxWidth() // Tüm genişliği kapla
        ) {
            Column(
                modifier = Modifier.padding(16.dp) // İç boşluk
            ) {
                // Özellikler başlığı
                Text(
                    text = "Özellikler:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp)) // Küçük boşluk
                // Özellik listesi
                Text("• Online veri çekme") // İnternetten veri alma
                Text("• Offline veri saklama") // Yerel veritabanında saklama
                Text("• Arka plan senkronizasyonu") // Otomatik eşleştirme
                Text("• Veri yönetimi") // CRUD işlemleri
            }
        }
    }
}