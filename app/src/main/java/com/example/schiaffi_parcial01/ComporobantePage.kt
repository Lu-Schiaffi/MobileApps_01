package com.example.schiaffi_parcial01

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComporobantePage(
    navController: NavController,
    retiro: retiro,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),

        topBar = {
            TopAppBar(
                title = { Text("Comprobante") }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)

        ) {
            Text(
                text = "Retiro realizado",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                "Retiraste",
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                "$ ${retiro.monto}",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                "Cuenta: ${retiro.from}",
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                "Fecha: ${retiro.fecha}",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun ComporobantePagePreview() {
    val navController = rememberNavController()
    val retiro: retiro = retiro(
        monto = 1000.0,
        from = "123456789/0",
        fecha = LocalDateTime.now()
    )
    ComporobantePage(navController, retiro)
}