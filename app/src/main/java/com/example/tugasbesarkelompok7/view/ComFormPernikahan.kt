package com.example.tugasbesarkelompok7.view

import android.R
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
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuAnchorType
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
import com.example.tugasbesarkelompok7.viewmodel.ViewModelPernikahan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComFormPernikahan(
    viewModel: ViewModelPernikahan,
    penghuluViewModel: ViewModelPenghulu,
    userRole: String = "user"
) {
    val isAdmin = userRole.equals("admin", ignoreCase = true)
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }

    var expandedPenghulu by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.ambilPernikahan()
        penghuluViewModel.ambilPenghulu()
    }

    val statusList = listOf("Terdaftar", "Selesai", "Batal")
    val penghuluOptions = remember(penghuluViewModel.listPenghulu) {
        listOf("Belum Ditentukan") + penghuluViewModel.listPenghulu.map { it.nama ?: "" }
    }

    Scaffold(
        containerColor = Color(0xFFF5F8F6),
        topBar = {
            TopAppBar(
                title = { Text(text = if (isAdmin) "Data Pernikahan (Admin)" else "Pengajuan & Status Nikah") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0B663A),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.clearForm()
                    if (!isAdmin) {
                        viewModel.penghuluNikah = "Belum Ditentukan"
                        viewModel.statusNikah = "Terdaftar"
                    }
                    showDialog = true },
                containerColor = Color(0xFF28543E),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Nikah")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (viewModel.isLoading && viewModel.listPernikahan.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(viewModel.listPernikahan) { nikah ->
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
                                        text = "${nikah.nama_suami ?: "-"} & ${nikah.nama_istri ?: "-"}",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0D3B24)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))

                                    // NIK hanya ditampilkan khusus untuk Role Admin
                                    if (isAdmin) {
                                        Text(
                                            text = "NIK Suami: ${nikah.nik_suami ?: "-"}",
                                            fontSize = 12.sp,
                                            color = Color(0xFF28543E)
                                        )
                                        Text(
                                            text = "NIK Istri: ${nikah.nik_istri ?: "-"}",
                                            fontSize = 12.sp,
                                            color = Color(0xFF28543E)
                                        )
                                    }

                                    Text(text = "Tanggal Nikah: ${nikah.tanggal_nikah ?: "-"}", fontSize = 12.sp, color = Color(0xFF28543E))
                                    Text(text = "Lokasi Akad: ${nikah.lokasi ?: "-"}", fontSize = 12.sp, color = Color(0xFF28543E))
                                    Text(
                                        text = "Penghulu: ${if (nikah.penghulu.isNullOrBlank()) "Belum Ditentukan" else nikah.penghulu}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF28543E)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    AssistChip(
                                        onClick = { },
                                        label = { Text("Status: ${nikah.status ?: "Terdaftar"}") },
                                        colors = AssistChipDefaults.assistChipColors(
                                            containerColor = Color(0xFF28543E),
                                            labelColor = Color.White
                                        ),
                                        border = null
                                    )
                                }

                                if (isAdmin) {
                                    Row {
                                        IconButton(onClick = {
                                            viewModel.editPernikahan(nikah)
                                            showDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Edit,
                                                contentDescription = "Edit",
                                                tint = Color(0xFF28543E)
                                            )
                                        }

                                        IconButton(onClick = {
                                            selectedIdForDelete = nikah.id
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

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = {
                    Text(if (viewModel.idPernikahan.isEmpty()) (if (isAdmin) "Input Nikah Baru" else "Form Pengajuan Nikah") else "Edit Pernikahan")
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = viewModel.namaSuami,
                            onValueChange = { viewModel.namaSuami = it },
                            label = { Text("Nama Calon Suami") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.nikSuami,
                            onValueChange = { viewModel.nikSuami = it },
                            label = { Text("NIK Suami") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.namaIstri,
                            onValueChange = { viewModel.namaIstri = it },
                            label = { Text("Nama Calon Istri") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.nikIstri,
                            onValueChange = { viewModel.nikIstri = it },
                            label = { Text("NIK Istri") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.tanggalNikah,
                            onValueChange = { viewModel.tanggalNikah = it },
                            label = { Text("Tanggal Nikah (DD-MM-YYYY)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.lokasiNikah,
                            onValueChange = { viewModel.lokasiNikah = it },
                            label = { Text("Lokasi Akad") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (isAdmin) {
                            ExposedDropdownMenuBox(
                                expanded = expandedPenghulu,
                                onExpandedChange = { expandedPenghulu = !expandedPenghulu }
                            ) {
                                OutlinedTextField(
                                    value = viewModel.penghuluNikah,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Pilih Penghulu") },
                                    trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                                    modifier = Modifier
                                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = expandedPenghulu,
                                    onDismissRequest = { expandedPenghulu = false }
                                ) {
                                    penghuluOptions.forEach { option ->
                                        DropdownMenuItem(
                                            text = { Text(option) },
                                            onClick = {
                                                viewModel.penghuluNikah = option
                                                expandedPenghulu = false
                                            }
                                        )
                                    }
                                }
                            }

                            ExposedDropdownMenuBox(
                                expanded = expandedStatus,
                                onExpandedChange = { expandedStatus = !expandedStatus }
                            ) {
                                OutlinedTextField(
                                    value = viewModel.statusNikah,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Status Nikah") },
                                    trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                                    modifier = Modifier
                                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = expandedStatus,
                                    onDismissRequest = { expandedStatus = false }
                                ) {
                                    statusList.forEach { option ->
                                        DropdownMenuItem(
                                            text = { Text(option) },
                                            onClick = {
                                                viewModel.statusNikah = option
                                                expandedStatus = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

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
            AlertDialog(
                onDismissRequest = { showSaveConfirmDialog = false },
                title = { Text("Konfirmasi") },
                text = { Text("Yakin ingin menyimpan data pernikahan?") },
                confirmButton = {
                    Button(onClick = {
                        showSaveConfirmDialog = false
                        viewModel.simpanPernikahan { }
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
                text = { Text("Yakin ingin menghapus data pernikahan?") },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        onClick = {
                            showDeleteConfirmDialog = false
                            selectedIdForDelete?.let { id ->
                                viewModel.bersihkanPernikahan(id)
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