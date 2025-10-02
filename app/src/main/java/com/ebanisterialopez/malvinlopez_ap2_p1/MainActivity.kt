package com.ebanisterialopez.malvinlopez_ap2_p1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens.EntradaFormScreen
import com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens.EntradaListScreen
import com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.viewmodel.EntradaHuacalViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MainApp() }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val viewModel: EntradaHuacalViewModel = viewModel()

    NavHost(navController, startDestination = "list") {

        composable("list") {
            EntradaListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate("form/new") },
                onEditClick = { entrada ->
                    navController.navigate("form/edit/${entrada.idEntrada}")
                },
                onDeleteClick = { entrada ->
                    viewModel.delete(entrada)
                }
            )
        }

        composable("form/new") {
            EntradaFormScreen(
                viewModel = viewModel,
                entradaId = -1,
                onSave = { navController.popBackStack() }
            )
        }

        composable(
            "form/edit/{entradaId}",
            arguments = listOf(navArgument("entradaId") { type = NavType.IntType })
        ) { backStackEntry ->
            val entradaId = backStackEntry.arguments?.getInt("entradaId") ?: -1
            EntradaFormScreen(
                viewModel = viewModel,
                entradaId = entradaId,
                onSave = { navController.popBackStack() }
            )
        }
    }
}