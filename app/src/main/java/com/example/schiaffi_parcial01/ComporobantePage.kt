package com.example.schiaffi_parcial01

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComporobantePage(
    navController: NavController,
    retiro: retiro,
    modifier: Modifier = Modifier
) {
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
    Scaffold(
        modifier = modifier.fillMaxSize(),

        topBar = { TopBarComprobante() },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {}
            ) {
                Text(text = "Download")
            }
        }

    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally


        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Retiro realizado",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Retiraste",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "$ ${retiro.monto}",
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Cuenta: ${retiro.from}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Comprobante: ${retiro.id.takeLast(5)}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                "Fecha: ${retiro.fecha.format(formatter)}",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(16.dp))


        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComprobante() {
    CenterAlignedTopAppBar(
        title = { Text("Comprobante") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun ComporobantePagePreview() {
    val navController = rememberNavController()
    val retiro = retiro(
        monto = 1000.0,
        from = "123456789/0",
        fecha = LocalDateTime.now()
    )
    ComporobantePage(navController, retiro)
}