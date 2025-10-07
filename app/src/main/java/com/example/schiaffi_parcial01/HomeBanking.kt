package com.example.schiaffi_parcial01

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.time.LocalDateTime


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeBanking(
    navController: NavController,
    listaCajaAhorro: MutableList<cajaAhorro>,
    listaRetiro: MutableList<retiro>,

    modifier: Modifier = Modifier
) {
    //var retiro: retiro
    var montoRetiro: Double = 0.0
    var errorFlag: Boolean = false

    Scaffold(
        modifier = modifier.fillMaxSize(),

        topBar = {
            TopAppBar(
                title = { Text("Parcial 1 Lucia Schiaffi") }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {
            Text("Hola")
            Card {
                Text("Cuenta ${listaCajaAhorro[0].numCuenta}")
                Text("Saldo: $${listaCajaAhorro[0].saldo}")
            }
            Card {
                OutlinedTextField(
                    label = { Text("Ingrese monto") },
                    placeholder = { Text("0.00") },
                    value = "",
                    onValueChange = { montoRetiro = it.toDouble() },
                    modifier = modifier.padding(12.dp)
                )
                Button(
                    onClick = {
                        if (montoRetiro <= listaCajaAhorro[0].saldo) {
                            listaCajaAhorro[0].saldo -= montoRetiro
                            val retiro: retiro = retiro(
                                monto = montoRetiro,
                                from = listaCajaAhorro[0].numCuenta,
                                fecha = LocalDateTime.now()
                            )
                            listaRetiro.add(retiro)
                            navController.navigate("comprobante/${retiro.id}")
                        } else {
                            errorFlag = true
                        }
                    },
                    modifier = modifier.align(Alignment.End)
                ) {
                    Text(text = "Retirar")
                }
            }
        }

    }
}

@Composable
fun retirar(montoActual: Double, montoRetiro: Double) {

}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun HomeBankingPreview() {
    val navController = rememberNavController()
    val listaCajaAhorro = rememberSaveable { mutableStateListOf<cajaAhorro>() }
    val cajaAhorro = cajaAhorro(numCuenta = "123456789/0", saldo = 10000.00)
    listaCajaAhorro.add(cajaAhorro)
    val listaRetiro = rememberSaveable { mutableStateListOf<retiro>() }
    HomeBanking(navController, listaCajaAhorro, listaRetiro)
}