package com.example.ecofruithub.screens.seller

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.ecofruithub.ui.theme.EcoGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreInfoScreen(navController: NavHostController) {
    var storeName by remember { mutableStateOf("Green Valley Fruits") }
    var location by remember { mutableStateOf("Manila, Philippines") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Store Info") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = EcoGreen)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = storeName,
                onValueChange = { storeName = it },
                label = { Text("Store Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Location") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = { /* Save later */ },
                colors = ButtonDefaults.buttonColors(containerColor = EcoGreen),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Changes")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun StoreInfoScreenPreview() {
    val navController = rememberNavController()
    StoreInfoScreen(navController)
}
