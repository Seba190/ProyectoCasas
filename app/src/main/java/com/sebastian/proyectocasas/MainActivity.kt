package com.sebastian.proyectocasas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sebastian.proyectocasas.ui.screens.PantallaDetalleCasa
import com.sebastian.proyectocasas.ui.screens.PantallaFormulario
import com.sebastian.proyectocasas.ui.screens.PantallaGaleria
import com.sebastian.proyectocasas.ui.screens.PantallaInfo
import com.sebastian.proyectocasas.ui.screens.PantallaInicio
import com.sebastian.proyectocasas.ui.theme.ProyectoCasasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CasasApp()
        }
    }
}

@Composable
fun CasasApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            PantallaInicio(navController)
        }
        composable("info") {
            PantallaInfo(navController)
        }
        composable("galeria") {
            PantallaGaleria(navController)
        }
        composable("formulario"){
            PantallaFormulario(navController)
        }
        composable("detalle/{id}", arguments = listOf(navArgument("id") {
            type = NavType.IntType
        })) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            PantallaDetalleCasa(navController, id)

        }
    }
}
