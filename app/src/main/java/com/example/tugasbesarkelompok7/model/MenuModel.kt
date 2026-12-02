package com.example.tugasbesarkelompok7.model

import androidx.compose.ui.graphics.vector.ImageVector

data class MenuModel(
    val ikon: ImageVector,
    val judul: String,
    val onClick: () -> Unit
)