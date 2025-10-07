package com.example.schiaffi_parcial01

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.schiaffi_parcial01.ui.theme.SchiaffiParcial01Theme
import java.time.LocalDateTime

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SchiaffiParcial01Theme {
                val navController = rememberNavController()

                val listaCajaAhorro = rememberSaveable {mutableStateListOf<cajaAhorro>()}
                val cajaAhorro = cajaAhorro(numCuenta = "123456789/0",saldo = 10000.00)
                listaCajaAhorro.add(cajaAhorro)

                val listaRetiro = rememberSaveable {mutableStateListOf<retiro>()}

                NavHost(
                    navController, startDestination = "page1"
                ){
                    composable("home"){HomeBanking(navController, listaCajaAhorro, listaRetiro)}
                    composable("comprobante/{idRetiro}"){ backstackEntry ->
                        val idRetiro = backstackEntry.arguments?.getString("idRetiro") ?: ""
                        val retiro = listaRetiro.find { it.id == idRetiro } ?: retiro(
                            monto = 0.0,
                            from = "",
                            fecha = LocalDateTime.now()
                        )
                        ComporobantePage(navController, retiro)}
                }

            }
        }
    }
}

/*
*   composable("detalle/{idTarea}") { backstackEntry ->
                        val idTarea = backstackEntry.arguments?.getString("idTarea") ?: ""
                        val tarea = listaTareas.find { it.id == idTarea } ?: Tarea(
                            titulo = "",
                            descripcion = ""
                        )
                        DetallesPage(tarea)
*
* */