package minks2.com.github.GS2_2025_RM552286_RM552455.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MenuScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Menu", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("imc") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cálculo de IMC")
        }

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = { navController.navigate("equipe") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Equipe")
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("login") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sair")
        }
    }
}
