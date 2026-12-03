package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

// Hands-on 2: Passing Data via Arguments
// Tugas: dari daftar item di Home, kirim `itemId` sebagai argumen route ke
// Detail, lalu tampilkan item yang sesuai.

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

// Route bertipe untuk tantangan menggunakan toRoute.
@Serializable
data class RouteDetailItem(
    val itemId: Int
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    // TODO 1: NavHost(navController, startDestination = "home") { ... }
    // TODO 2: composable("home") { HomeListScreen(navController) }
    // TODO 3: composable(
    //             route = "detail/{itemId}",
    //             arguments = listOf(navArgument("itemId") { type = NavType.IntType })
    //         ) { backStackEntry ->
    //             val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1
    //             DetailItemScreen(navController, itemId)
    //         }

    // Implementasi TODO 1-3:
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeListScreen(navController)
        }

        composable(
            route = "detail/{itemId}",
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1

            DetailItemScreen(
                navController = navController,
                itemId = itemId
            )
        }
    }
}

@Composable
private fun HomeListScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")

        daftarItem.forEach { item ->
            Button(
                onClick = {
                    // TODO 4: navController.navigate("detail/${item.id}")
                    navController.navigate("detail/${item.id}")
                }
            ) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemScreen(
    navController: NavHostController,
    itemId: Int
) {
    val item = daftarItem.find { it.id == itemId }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("< Kembali")
        }
    }
}

// TANTANGAN: Mengubah Passing Data menjadi route bertipe dengan toRoute.

@Composable
fun Handson2TypedScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "typedHome"
    ) {
        composable("typedHome") {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Daftar Item - Typed Route")

                daftarItem.forEach { item ->
                    Button(
                        onClick = {
                            navController.navigate(
                                RouteDetailItem(itemId = item.id)
                            )
                        }
                    ) {
                        Text(item.nama)
                    }
                }
            }
        }

        composable<RouteDetailItem> { backStackEntry ->
            val route = backStackEntry.toRoute<RouteDetailItem>()
            val item = daftarItem.find {
                it.id == route.itemId
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text("Detail Item - Typed Route")
                Text("ID: ${route.itemId}")
                Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")

                Button(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Text("< Kembali")
                }
            }
        }
    }
}
