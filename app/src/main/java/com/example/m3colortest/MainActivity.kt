package com.example.m3colortest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.m3colortest.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                // 1. State Management
                var selectedItem by remember { mutableIntStateOf(0) }
                val items = listOf("Home", "Favorites", "Settings")
                val icons = listOf(Icons.Filled.Home, Icons.Filled.Favorite, Icons.Filled.Settings)

                // 2. The Main Layout Shell
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,

                    topBar = {
                        TopAppBar(
                            title = { Text("My Blue & Orange App") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    },

                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                        ) {
                            items.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    selected = selectedItem == index,
                                    onClick = { selectedItem = index },
                                    icon = { Icon(icons[index], contentDescription = item) },
                                    label = null,
                                    colors = NavigationBarItemDefaults.colors(
                                        unselectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        unselectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        indicatorColor = MaterialTheme.colorScheme.primary,
                                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                        selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    // 3. The Actual Content Area
                    // Everything inside this Column appears in the middle of the screen
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding) // This prevents content from being under the bars
                            .padding(16.dp),        // Standard margin
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Welcome to ${items[selectedItem]}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        // ActionBlue Button
                        Button(
                            onClick = { /* Handle Blue Click */ },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text("Standard Action (Blue)")
                        }

                        // ActionOrange Button (Important Action)
                        ExtendedFloatingActionButton(
                            onClick = { /* Handle Orange Click */ },
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary,
                            icon = { Icon(Icons.Filled.Add, contentDescription = "Add") },
                            text = { Text("CREATE POST") }
                        )
                    }
                }
            }
        }
    }
}