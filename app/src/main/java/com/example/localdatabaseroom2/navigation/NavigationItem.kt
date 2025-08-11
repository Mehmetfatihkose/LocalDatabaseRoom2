package com.example.localdatabaseroom2.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object NoteList : NavigationItem("note_list", "Notlar", Icons.AutoMirrored.Filled.List)
    object AddNote : NavigationItem("add_note", "Ekle", Icons.Default.Add)
}