package com.example.tugasbesarkelompok7.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugasbesarkelompok7.viewmodel.ViewModelPenghulu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComFormPenghulu(
    viewModel: ViewModelPenghulu,
    userRole: String = "user"
) {
    val isAdmin = userRole.equals("admin", ignoreCase = true)
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.ambilPenghulu()
    }

    Scaffold(
        containerColor = Color(0xFFF5F8F6),
        topBar = {
            TopAppBar(
                title = { Text(text = if (isAdmin) "Data Penghulu (Admin)" else "Daftar Penghulu KUA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0B663A),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            if (isAdmin) {
                FloatingActionButton(
                    onClick = {
                        viewModel.clearForm()
                        showDialog = true },
                    containerColor = Color(0xFF28543E),
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Penghulu")
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (viewModel.isLoading && viewModel.listPenghulu.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(viewModel.listPenghulu) { penghulu ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFFFFFFF)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = penghulu.nama ?: "-",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0D3B24)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(text = "Jabatan: ${penghulu.jabatan ?: "-"}", fontSize = 14.sp, color = Color(0xFF28543E))
                                    Text(text = "No. HP: ${penghulu.no_hp ?: "-"}", fontSize = 14.sp, color = Color(0xFF28543E))
                                    Text(text = "Alamat: ${penghulu.alamat ?: "-"}", fontSize = 14.sp, color = Color(0xFF28543E))
                                    if (isAdmin) {
                                        Text(text = "NIP: ${penghulu.nip ?: "-"}", fontSize = 13.sp, color = Color(0xFF28543E))
                                    }
                                }

                                if (isAdmin) {
                                    Row {
                                        IconButton(onClick = {
                                            viewModel.editPenghulu(penghulu)
                                            showDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Edit,
                                                contentDescription = "Edit",
                                                tint = Color(0xFF28543E)
                                            )
                                        }

                                        IconButton(onClick = {
                                            selectedIdForDelete = penghulu.id
                                            showDeleteConfirmDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Delete,
                                                contentDescription = "Hapus",
                                                tint = Color.Red
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDialog && isAdmin) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = {
                    Text(if (viewModel.idPenghulu.isEmpty()) "Tambah Penghulu Baru" else "Edit Data Penghulu")
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = viewModel.nipPenghulu,
                            onValueChange = { viewModel.nipPenghulu = it },
                            label = { Text("NIP") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.namaPenghulu,
                            onValueChange = { viewModel.namaPenghulu = it },
                            label = { Text("Nama Lengkap") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.jabatanPenghulu,
                            onValueChange = { viewModel.jabatanPenghulu = it },
                            label = { Text("Jabatan") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.noHpPenghulu,
                            onValueChange = { viewModel.noHpPenghulu = it },
                            label = { Text("No. HP") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.alamatPenghulu,
                            onValueChange = { viewModel.alamatPenghulu = it },
                            label = { Text("Alamat Tempat Tinggal") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        viewModel.errorMessage?.let { error ->
                            Text(text = error, color = MaterialTheme.colorScheme.error)
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        viewModel.cekValidasiForm {
                            showDialog = false
                            showSaveConfirmDialog = true
                        }
                    }) {
                        Text("Simpan")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }

        if (showSaveConfirmDialog) {
            val isEdit = viewModel.idPenghulu.isNotEmpty()
            val pesanKonfirmasi = if (isEdit) "Yakin ingin menyimpan perubahan?" else "Yakin ingin menyimpan data?"

            AlertDialog(
                onDismissRequest = { showSaveConfirmDialog = false },
                title = { Text("Konfirmasi") },
                text = { Text(pesanKonfirmasi) },
                confirmButton = {
                    Button(onClick = {
                        showSaveConfirmDialog = false
                        viewModel.simpanPenghulu { }
                    }) {
                        Text("Ya")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showSaveConfirmDialog = false
                        showDialog = true
                    }) {
                        Text("Tidak")
                    }
                }
            )
        }

        if (showDeleteConfirmDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteConfirmDialog = false },
                title = { Text("Konfirmasi Hapus") },
                text = { Text("Yakin ingin menghapus data penghulu?") },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        onClick = {
                            showDeleteConfirmDialog = false
                            selectedIdForDelete?.let { id ->
                                viewModel.bersihkanPenghulu(id)
                            }
                        }
                    ) {
                        Text("Ya, Hapus")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteConfirmDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}