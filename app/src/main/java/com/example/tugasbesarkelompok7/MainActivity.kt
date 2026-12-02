package com.example.tugasbesarkelompok7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tugasbesarkelompok7.ui.theme.TugasBesarKelompok7Theme
import com.example.tugasbesarkelompok7.view.ComBeranda
import com.example.tugasbesarkelompok7.view.ComFormBimbingan
import com.example.tugasbesarkelompok7.view.ComFormLogin
import com.example.tugasbesarkelompok7.view.ComFormPenghulu
import com.example.tugasbesarkelompok7.view.ComFormPernikahan
import com.example.tugasbesarkelompok7.view.ComFormUser
import com.example.tugasbesarkelompok7.view.ComMenu
import com.example.tugasbesarkelompok7.viewmodel.ViewModelBimbingan
import com.example.tugasbesarkelompok7.viewmodel.ViewModelLogin
import com.example.tugasbesarkelompok7.viewmodel.ViewModelPenghulu
import com.example.tugasbesarkelompok7.viewmodel.ViewModelPernikahan
import com.example.tugasbesarkelompok7.viewmodel.ViewModelUser

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TugasBesarKelompok7Theme {
                val navController = rememberNavController()
                var currentRole by remember { mutableStateOf("user") }

                // NavHost untuk mengatur Alur Navigasi antar Halaman (Sesuai Struktur ProjectPraUAS)
                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    // Halaman 1: Login & Register
                    composable("login") {
                        val viewModelLogin: ViewModelLogin = viewModel()
                        ComFormLogin(
                            viewModel = viewModelLogin,
                            onLoginSuccess = { nama, role ->
                                currentRole = role
                                navController.navigate("beranda/$nama") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }

                    // Halaman 2: Beranda
                    composable("beranda/{username}") { backStackEntry ->
                        val username = backStackEntry.arguments?.getString("username") ?: "Pengguna"
                        ComBeranda(
                            username = username,
                            navController = navController
                        )
                    }

                    // Halaman 3: Menu Utama KUA
                    composable("halaman_menu") {
                        ComMenu(
                            navController = navController,
                            userRole = currentRole
                        )
                    }

                    // Halaman 4: CRUD Data Penghulu
                    composable("data_penghulu") {
                        val penghuluViewModel: ViewModelPenghulu = viewModel()
                        ComFormPenghulu(
                            viewModel = penghuluViewModel,
                            userRole = currentRole
                        )
                    }

                    // Halaman 5: CRUD / Pengajuan Pernikahan
                    composable("data_pernikahan") {
                        val pernikahanViewModel: ViewModelPernikahan = viewModel()
                        val penghuluViewModel: ViewModelPenghulu = viewModel()
                        ComFormPernikahan(
                            viewModel = pernikahanViewModel,
                            penghuluViewModel = penghuluViewModel,
                            userRole = currentRole
                        )
                    }

                    // Halaman 6: CRUD Bimbingan Pranikah
                    composable("bimbingan_pranikah") {
                        val bimbinganViewModel: ViewModelBimbingan = viewModel()
                        val pernikahanViewModel: ViewModelPernikahan = viewModel()
                        ComFormBimbingan(
                            viewModel = bimbinganViewModel,
                            pernikahanViewModel = pernikahanViewModel,
                            userRole = currentRole
                        )
                    }

                    // Halaman 7: CRUD Data User (Admin)
                    composable("data_user") {
                        val userViewModel: ViewModelUser = viewModel()
                        ComFormUser(viewModel = userViewModel)
                    }
                }
            }
        }
    }
}