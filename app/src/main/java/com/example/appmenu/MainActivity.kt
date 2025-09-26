package com.example.appmenu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appmenu.ui.theme.AppMenuTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppMenuTheme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}

// 🔹 Navegación general
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { CustomScaffold(navController) }
        composable("profile") { ProfileScreen() }
        composable("music") { MusicScreen() }
        composable("map") { MapScreen() }
        composable("calendar") { CalendarScreen() }
        composable("settings") { SettingsScreen() }
    }
}

// 🔹 Estructura principal
@Composable
fun CustomScaffold(navController: NavHostController) {
    Scaffold(
        topBar = { CustomTopBar(navController) },
        bottomBar = { CustomBottomBar(navController) },
        floatingActionButton = { CustomFAB() },
        content = { padding -> CustomContent(padding) }
    )
}

// 🔹 Barra superior
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavHostController) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = "Menu")
            }
        },
        title = { Text(text = "AppMenu") },
        actions = {
            IconButton(onClick = { }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Search")
            }
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Profile")
            }
        }
    )
}

// 🔹 Barra inferior con íconos únicos
@Composable
fun CustomBottomBar(navController: NavHostController) {
    BottomAppBar {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = { navController.navigate("music") }) {
                Icon(Icons.Outlined.MusicNote, contentDescription = "Music")
            }
            IconButton(onClick = { navController.navigate("map") }) {
                Icon(Icons.Outlined.Map, contentDescription = "Map")
            }
            IconButton(onClick = { navController.navigate("calendar") }) {
                Icon(Icons.Outlined.CalendarMonth, contentDescription = "Calendar")
            }
            IconButton(onClick = { navController.navigate("settings") }) {
                Icon(Icons.Outlined.Settings, contentDescription = "Settings")
            }
        }
    }
}

// 🔹 Botón flotante
@Composable
fun CustomFAB() {
    FloatingActionButton(onClick = { /* Acción pendiente */ }) {
        Text(text = "+", fontSize = 24.sp)
    }
}
@Composable
fun CustomContent(padding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Bienvenido a mi App en Compose",
            fontSize = 20.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Este es el área central donde aparecerá el contenido",
            fontSize = 16.sp,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text("👤 Perfil de Usuario", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
        Text("Nombre: Jorge", modifier = Modifier.padding(16.dp))
        Text("Correo: Jorge.Nina@tecsup.edu.pe", modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun MusicScreen() {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("🎵 Pantalla de Música", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun MapScreen() {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("🗺️ Pantalla de Mapa", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun CalendarScreen() {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("📅 Pantalla de Calendario", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun SettingsScreen() {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("⚙️ Pantalla de Configuración", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
    }
}

// 🔹 Vista previa
@Preview(showBackground = true)
@Composable
fun PreviewScaffold() {
    AppMenuTheme {
        val navController = rememberNavController()
        AppNavigation(navController)
    }
}
