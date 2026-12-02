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
import com.example.tugasbesarkelompok7.viewmodel.ViewModelBimbingan
import com.example.tugasbesarkelompok7.viewmodel.ViewModelPernikahan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComFormBimbingan(
    viewModel: ViewModelBimbingan,
    pernikahanViewModel: ViewModelPernikahan,
    userRole: String = "user"
) {
    val isAdmin = userRole.equals("admin", ignoreCase = true)
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }

    var expandedPasangan by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.ambilBimbingan()
        pernikahanViewModel.ambilPernikahan()
    }

    val statusList = listOf("Dijadwalkan", "Selesai", "Tidak Hadir")
    val pasanganOptions = remember(pernikahanViewModel.listPernikahan) {
        if (pernikahanViewModel.listPernikahan.isEmpty()) listOf("Belum Ada Data Pernikahan")
        else pernikahanViewModel.listPernikahan.map { "${it.nama_suami} & ${it.nama_istri}" }
    }

    Scaffold(
        containerColor = Color(0xFFF5F8F6),
        topBar = {
            TopAppBar(
                title = { Text(text = if (isAdmin) "Data Bimbingan Pranikah (Admin)" else "Jadwal Bimbingan Pranikah") },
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
                        if (pasanganOptions.isNotEmpty()) {
                            viewModel.namaPasangan = pasanganOptions.first()
                        }
                        showDialog = true
                    },
                    containerColor = Color(0xFF28543E),
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Bimbingan")
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (viewModel.isLoading && viewModel.listBimbingan.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(viewModel.listBimbingan) { bimbingan ->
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
                                        text = bimbingan.nama_pasangan ?: "-",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0D3B24)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(text = "Materi: ${bimbingan.materi ?: "-"}", fontSize = 14.sp, color = Color(0xFF28543E))
                                    Text(text = "Tanggal: ${bimbingan.tanggal_bimbingan ?: "-"}", fontSize = 14.sp, color = Color(0xFF28543E))
                                    Text(text = "Jam: ${bimbingan.jam_bimbingan ?: "09:00 WIB"}", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF28543E))
                                    Spacer(modifier = Modifier.height(6.dp))
                                    AssistChip(
                                        onClick = { },
                                        label = { Text("Status: ${bimbingan.status ?: "Dijadwalkan"}") },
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
                                            viewModel.editBimbingan(bimbingan)
                                            showDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Edit,
                                                contentDescription = "Edit",
                                                tint = Color(0xFF0D3B24)
                                            )
                                        }

                                        IconButton(onClick = {
                                            selectedIdForDelete = bimbingan.id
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
                    Text(if (viewModel.idBimbingan.isEmpty()) "Tambah Jadwal Bimbingan" else "Edit Bimbingan Pranikah")
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        ExposedDropdownMenuBox(
                            expanded = expandedPasangan,
                            onExpandedChange = { expandedPasangan = !expandedPasangan }
                        ) {
                            OutlinedTextField(
                                value = viewModel.namaPasangan,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Pilih Pasangan") },
                                trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                                modifier = Modifier
                                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = expandedPasangan,
                                onDismissRequest = { expandedPasangan = false }
                            ) {
                                pasanganOptions.forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text(option) },
                                        onClick = {
                                            viewModel.namaPasangan = option
                                            expandedPasangan = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = viewModel.materiBimbingan,
                            onValueChange = { viewModel.materiBimbingan = it },
                            label = { Text("Materi Bimbingan") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.jamBimbingan,
                            onValueChange = { viewModel.jamBimbingan = it },
                            label = { Text("Jam Bimbingan") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = viewModel.tanggalBimbingan,
                            onValueChange = { viewModel.tanggalBimbingan = it },
                            label = { Text("Tanggal Bimbingan (YYYY-MM-DD)") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        ExposedDropdownMenuBox(
                            expanded = expandedStatus,
                            onExpandedChange = { expandedStatus = !expandedStatus }
                        ) {
                            OutlinedTextField(
                                value = viewModel.statusBimbingan,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Status Bimbingan") },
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
                                            viewModel.statusBimbingan = option
                                            expandedStatus = false
                                        }
                                    )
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
                text = { Text("Yakin ingin menyimpan jadwal bimbingan?") },
                confirmButton = {
                    Button(onClick = {
                        showSaveConfirmDialog = false
                        viewModel.simpanBimbingan { }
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
                text = { Text("Yakin ingin menghapus jadwal bimbingan?") },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        onClick = {
                            showDeleteConfirmDialog = false
                            selectedIdForDelete?.let { id ->
                                viewModel.bersihkanBimbingan(id)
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