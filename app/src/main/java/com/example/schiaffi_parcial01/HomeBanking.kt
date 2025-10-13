package com.example.schiaffi_parcial01

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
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
    var montoRetiroString by remember { mutableStateOf(value = "") }
    var montoRetiro by remember { mutableDoubleStateOf(value = 0.0) }
    var errorFlag by remember { mutableStateOf(value = false) }

    var errorTitle by remember { mutableStateOf(value = "") }
    var errorDescription by remember { mutableStateOf(value = "") }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopBar() },
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Retirar dinero",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Cuenta ${listaCajaAhorro[0].numCuenta}")

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                label = { Text("Ingrese monto") },
                placeholder = { Text("0.00") },
                value = montoRetiroString,
                onValueChange = { montoRetiroString = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "$${listaCajaAhorro[0].saldo}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "SALDO DISPONIBLE",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))


            Button(
                onClick = {
                    try {
                        montoRetiro = montoRetiroString.toDouble()
                        if (montoRetiro <= listaCajaAhorro[0].saldo && montoRetiro > 0.0) {
                            listaCajaAhorro[0].saldo -= montoRetiro
                            val retiro = retiro(
                                monto = montoRetiro,
                                from = listaCajaAhorro[0].numCuenta,
                                fecha = LocalDateTime.now()
                            )
                            listaRetiro.add(retiro)
                            navController.navigate("comprobante/${retiro.id}")
                        } else {
                            errorTitle = "Saldo insuficiente"
                            errorDescription =
                                "No hay suficiente saldo en tu cuenta para realizar el retiro"
                            errorFlag = true
                        }
                    } catch (e: NumberFormatException) {
                        errorTitle = "Monto no válido"
                        errorDescription = "Ingrese un monto válido"
                        errorFlag = true
                    }
                }
            ) {
                Text(text = "Retirar")
            }
        }
    }

    if (errorFlag) {
        ShowErrorAlertDialog(
            title = errorTitle,
            description = errorDescription,
            onConfirm = {
                montoRetiro = 0.0
                montoRetiroString = ""
                errorFlag = false
            },
            onDismiss = {
                montoRetiro = 0.0
                montoRetiroString = ""
                errorFlag = false
            }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    CenterAlignedTopAppBar(
        title = { Text("Parcial 1 Lucia Schiaffi") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
fun ShowErrorAlertDialog(
    title: String,
    description: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        title = { Text(title) },
        text = {
            Column {
                Text(description)
            }
        },
        onDismissRequest = {
            onDismiss()
        },
        confirmButton = {
            Button(onClick = {
                onConfirm()
            }) { Text("Ok") }
        })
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