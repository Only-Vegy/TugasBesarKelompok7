package com.example.tugasbesarkelompok7.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PersonSearch
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tugasbesarkelompok7.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComMenu(
    navController: NavController,
    userRole: String = "user"
) {
    val isAdmin = userRole.equals("admin", ignoreCase = true)

    val daftarFoto = listOf(
        R.drawable.nikah1,
        R.drawable.nikah2,
        R.drawable.nikah3,
        R.drawable.nikah4
    )

    Scaffold(
        containerColor = Color(0xFFF5F8F6),
        topBar = {
            TopAppBar(
                title = { Text("Aplikasi KUA Mobile", fontWeight = FontWeight.Bold) },
                actions = {
                    if (isAdmin) Text(
                        text = "${userRole.uppercase()} ",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                    IconButton(onClick = {
                        navController.navigate("login") {
                            popUpTo("halaman_menu") { inclusive = true }
                        }
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0B663A),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // gambar slide
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(daftarFoto) { foto ->
                    Image(
                        painter = painterResource(id = foto),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(260.dp)
                            .height(160.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFFFF)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = if (isAdmin) "Administrator KUA" else "Layanan Pengguna KUA",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D3B24)
                    )
                    Text(
                        text = "Selamat Datang di Portal Layanan KUA,",
                        fontSize = 12.sp,
                        color = Color(0xFF28543E)
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = "Dari Akad yang Sah, Lahirlah Rumah Tangga yang Penuh Berkah.",
                        fontSize = 12.sp,
                        color = Color(0xFF28543E)
                    )
                }
            }

            Text(
                text = if (isAdmin) "Menu Administrator KUA" else "Menu Layanan KUA",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )

            if (isAdmin) {
                MenuCardItem(
                    title = "Data User (Kelola Akun)",
                    description = "Manajemen kelola data akun admin & pengguna terdaftar",
                    icon = Icons.Default.Group,
                    onClick = { navController.navigate("data_user") }
                )
            }

            MenuCardItem(
                title = if (isAdmin) "Data Penghulu" else "Daftar Penghulu KUA",
                description = if (isAdmin) "Manajemen kelola data petugas penghulu KUA" else "Lihat informasi dan daftar kontak penghulu KUA",
                icon = Icons.Default.PersonSearch,
                onClick = { navController.navigate("data_penghulu") }
            )

            MenuCardItem(
                title = if (isAdmin) "Data Pernikahan" else "Pengajuan & Status Pernikahan",
                description = if (isAdmin) "Kelola & verifikasi pendaftaran nikah, tentukan penghulu" else "Ajukan pendaftaran nikah & lihat status pendaftaran",
                icon = Icons.Default.Favorite,
                onClick = { navController.navigate("data_pernikahan") }
            )

            MenuCardItem(
                title = if (isAdmin) "Bimbingan Pranikah" else "Jadwal Bimbingan Pranikah",
                description = if (isAdmin) "Kelola jadwal dan materi bimbingan calon pengantin" else "Lihat jadwal bimbingan dan materi kursus pengantin",
                icon = Icons.Default.Book,
                onClick = { navController.navigate("bimbingan_pranikah") }
            )
        }
    }
}

@Composable
fun MenuCardItem(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF),
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(40.dp),
                tint = Color(0xFF147A48)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0D3B24)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = Color(0xFF28543E)
                )
            }
        }
    }
}