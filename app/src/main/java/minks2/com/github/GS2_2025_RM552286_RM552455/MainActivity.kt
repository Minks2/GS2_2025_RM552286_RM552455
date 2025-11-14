package minks2.com.github.GS2_2025_RM552286_RM552455

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import minks2.com.github.GS2_2025_RM552286_RM552455.screens.EquipeScreen
import minks2.com.github.GS2_2025_RM552286_RM552455.screens.ImcScreen
import minks2.com.github.GS2_2025_RM552286_RM552455.screens.LoginScreen
import minks2.com.github.GS2_2025_RM552286_RM552455.screens.MenuScreen
import minks2.com.github.GS2_2025_RM552286_RM552455.ui.theme.GS2_2025_RM552286_RM552455Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GS2_2025_RM552286_RM552455Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") { LoginScreen(navController) }
        composable("menu") { MenuScreen(navController) }
        composable("imc") { ImcScreen(navController) }
        composable("equipe") { EquipeScreen(navController) }
    }
}
