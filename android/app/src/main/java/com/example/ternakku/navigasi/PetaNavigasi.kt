package com.example.ternakku.navigasi

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.ternakku.modeldata.Sesi
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.ui.DetailScreen
import com.example.ternakku.ui.FormHewanScreen
import com.example.ternakku.ui.KatalogScreen
import com.example.ternakku.ui.LoginScreen
import com.example.ternakku.viewmodel.KatalogViewModel
import com.example.ternakku.viewmodel.LoginViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

private const val GRAF = "ternak"
private const val KATALOG = "katalog"
private const val DETAIL = "detail"
private const val TAMBAH = "tambah"
private const val EDIT = "edit"
private const val ID = "id"

@Composable
fun PetaNavigasi(repository: RepositoryTernak) {
    val login: LoginViewModel = viewModel(factory = PenyediaViewModel.login(repository))
    val status by login.status.collectAsStateWithLifecycle()
    val sesi = status.sesi
    if (sesi == null) {
        LoginScreen(
            status = status,
            masuk = login::login,
            daftar = login::register,
            bersihkanPesan = login::bersihkanPesan,
        )
    } else {
        key(sesi.token) { NavigasiKatalog(repository, sesi, login::keluar) }
    }
}

@Composable
private fun NavigasiKatalog(repository: RepositoryTernak, sesi: Sesi, keluar: (Boolean) -> Unit) {
    val nav = rememberNavController()
    val tutupSesi: (Boolean) -> Unit = { kedaluwarsa ->
        nav.popBackStack(GRAF, inclusive = true)
        keluar(kedaluwarsa)
    }
    NavHost(navController = nav, startDestination = GRAF) {
        navigation(startDestination = KATALOG, route = GRAF) {
            composable(KATALOG) { entry ->
                val vm = viewModelKatalog(nav, entry, repository, sesi, tutupSesi)
                LaunchedEffect(entry) { vm.muatKatalog() }
                val status by vm.katalog.collectAsStateWithLifecycle()
                KatalogScreen(status, sesi.user.username, vm::muatKatalog,
                    tambah = { nav.buka(TAMBAH) },
                    detail = { nav.buka("$DETAIL/$it") },
                    keluar = { tutupSesi(false) },
                )
            }
            composable("$DETAIL/{$ID}", arguments = listOf(navArgument(ID) { type = NavType.IntType })) { entry ->
                val id = requireNotNull(entry.arguments).getInt(ID)
                val vm = viewModelKatalog(nav, entry, repository, sesi, tutupSesi)
                LaunchedEffect(entry, id) {
                    vm.bersihkanPesan()
                    vm.muatDetail(id)
                }
                val info by vm.detail.collectAsStateWithLifecycle()
                val perubahan by vm.perubahan.collectAsStateWithLifecycle()
                DetailScreen(
                    status = info.copy(data = info.data?.takeIf { it.id == id }),
                    perubahan = perubahan,
                    muat = { vm.muatDetail(id) },
                    edit = { nav.buka("$EDIT/$id") },
                    hapus = { vm.hapus(id) { nav.popBackStack(KATALOG, inclusive = false) } },
                    kembali = { nav.popBackStack() },
                )
            }
            composable(TAMBAH) { entry ->
                val vm = viewModelKatalog(nav, entry, repository, sesi, tutupSesi)
                LaunchedEffect(entry) { vm.bersihkanPesan() }
                val perubahan by vm.perubahan.collectAsStateWithLifecycle()
                FormHewanScreen(
                    perubahan = perubahan,
                    simpan = { form ->
                        vm.simpan(null, form) { id ->
                            nav.navigate("$DETAIL/$id") { popUpTo(KATALOG) }
                        }
                    },
                    kembali = { nav.popBackStack() },
                )
            }
            composable("$EDIT/{$ID}", arguments = listOf(navArgument(ID) { type = NavType.IntType })) { entry ->
                val id = requireNotNull(entry.arguments).getInt(ID)
                val vm = viewModelKatalog(nav, entry, repository, sesi, tutupSesi)
                val detail by vm.detail.collectAsStateWithLifecycle()
                val perubahan by vm.perubahan.collectAsStateWithLifecycle()
                LaunchedEffect(entry, id) {
                    vm.bersihkanPesan()
                    if (vm.detail.value.data?.id != id) vm.muatDetail(id)
                }
                FormHewanScreen(
                    id = id,
                    detail = detail,
                    perubahan = perubahan,
                    muatUlang = { vm.muatDetail(id) },
                    simpan = { form ->
                        vm.simpan(id, form) {
                            vm.muatDetail(id)
                            nav.popBackStack()
                        }
                    },
                    kembali = { nav.popBackStack() },
                )
            }
        }
    }
}

@Composable
private fun viewModelKatalog(
    nav: NavController,
    entry: NavBackStackEntry,
    repository: RepositoryTernak,
    sesi: Sesi,
    tutupSesi: (Boolean) -> Unit,
): KatalogViewModel {
    val owner = remember(entry) { nav.getBackStackEntry(GRAF) }
    return viewModel(owner, factory = PenyediaViewModel.katalog(
        repository, sesi.token, sesiBerakhir = { tutupSesi(true) },
    ))
}

private fun NavController.buka(rute: String) {
    navigate(rute) { launchSingleTop = true }
}
