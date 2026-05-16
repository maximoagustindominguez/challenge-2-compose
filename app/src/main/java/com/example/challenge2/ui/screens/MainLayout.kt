package com.example.challenge2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

val CreamBackground = Color(0xFFF4EDEB)
val DrawerSelectedBg = Color(0xFFFFD8CD)
val DrawerSelectedText = Color(0xFF2C160D)
val DrawerUnselectedText = Color(0xFF52433E)
val TextDark = Color(0xFF201A18)
val PrimaryOrange = Color(0xFF9A4521)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainLayout() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // 1. NUESTRO GPS
    val navController = rememberNavController()

    // 2. SABER DÓNDE ESTAMOS
    // Esto observa en tiempo real en qué ruta estamos parados
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "shop" // "shop" es el valor por defecto

    // 3. TÍTULO DINÁMICO
    // Un diccionario simple: Si la ruta es X, el título es Y.
    val topBarTitle = when (currentRoute) {
        "shop" -> "Shop list"
        "favorites" -> "Favourites"
        "profile" -> "Profile"
        "settings" -> "Settings"
        "detail" -> "Item Detail" // O "Leather boots", como prefieras
        else -> "App"
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = CreamBackground,
                modifier = Modifier.width(300.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                Text("Title", fontSize = 16.sp, color = TextDark, modifier = Modifier.padding(horizontal = 28.dp, vertical = 16.dp))
                Text("Section Header", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DrawerUnselectedText, modifier = Modifier.padding(horizontal = 28.dp, vertical = 8.dp))
                Spacer(modifier = Modifier.height(8.dp))

                // Menú: Shop List
                NavigationDrawerItem(
                    label = { Text("Shop list", fontWeight = FontWeight.Medium) },
                    selected = currentRoute == "shop", // Se pinta si estamos en esta ruta
                    onClick = {
                        navController.navigate("shop") { launchSingleTop = true } // Viajamos!
                        scope.launch { drawerState.close() }
                    },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = DrawerSelectedBg, selectedTextColor = DrawerSelectedText, selectedIconColor = DrawerSelectedText),
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                // Menú: Favourites
                NavigationDrawerItem(
                    label = { Text("Favourites", fontWeight = FontWeight.Medium) },
                    selected = currentRoute == "favorites",
                    onClick = {
                        navController.navigate("favorites") { launchSingleTop = true }
                        scope.launch { drawerState.close() }
                    },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    badge = { Text("3", color = if (currentRoute == "favorites") DrawerSelectedText else DrawerUnselectedText) },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = DrawerSelectedBg, selectedTextColor = DrawerSelectedText, selectedIconColor = DrawerSelectedText),
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                // Menú: Profile
                NavigationDrawerItem(
                    label = { Text("Profile", fontWeight = FontWeight.Medium) },
                    selected = currentRoute == "profile",
                    onClick = {
                        navController.navigate("profile") { launchSingleTop = true }
                        scope.launch { drawerState.close() }
                    },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = DrawerSelectedBg, selectedTextColor = DrawerSelectedText, selectedIconColor = DrawerSelectedText),
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                // Menú: Settings
                NavigationDrawerItem(
                    label = { Text("Settings", fontWeight = FontWeight.Medium) },
                    selected = currentRoute == "settings",
                    onClick = {
                        navController.navigate("settings") { launchSingleTop = true }
                        scope.launch { drawerState.close() }
                    },
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    colors = NavigationDrawerItemDefaults.colors(selectedContainerColor = DrawerSelectedBg, selectedTextColor = DrawerSelectedText, selectedIconColor = DrawerSelectedText),
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text(topBarTitle, fontSize = 22.sp, color = TextDark) }, // ¡USAMOS EL TÍTULO DINÁMICO ACÁ!
                    navigationIcon = {
                        // Si estamos en el detalle, mostramos flecha para volver. Sino, mostramos la hamburguesa.
                        if (currentRoute == "detail") {
                            IconButton(onClick = { navController.popBackStack() }) { // popBackStack = Volver atrás
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                        } else {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                            }
                        }
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate("profile") }) {
                            Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Profile")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = CreamBackground)
                )
            },
            containerColor = CreamBackground
        ) { innerPadding ->

            // 4. EL MAPA DE NAVEGACIÓN (NavHost)
            // Reemplazamos la pantalla fija por este contenedor dinámico
            NavHost(
                navController = navController,
                startDestination = "shop" // Pantalla de inicio
            ) {
                composable("shop") { ShopListScreen(innerPadding = innerPadding, navController = navController) }
                composable("favorites") { FavoritesScreen(innerPadding = innerPadding) }
                composable("profile") { ProfileScreen(innerPadding = innerPadding) }
                composable("settings") { SettingsScreen(innerPadding = innerPadding) }
                composable("detail") { ItemDetailScreen(innerPadding = innerPadding, navController = navController) }
            }
        }
    }
}