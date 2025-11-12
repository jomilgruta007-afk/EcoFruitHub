package com.example.ecofruithub.screens.customer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.ecofruithub.R
import com.example.ecofruithub.ui.theme.EcoGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseProductsScreen(navController: NavHostController) {
    // 🍇 Product data model
    data class Product(
        val name: String,
        val price: String,
        val quantity: String,
        val imageRes: Int
    )

    // 🧺 Sample product list with images + quantities
    val products = listOf(
        Product("Mango", "₱50/kg", "Available: 25 kg", R.drawable.mango),
        Product("Banana", "₱30/kg", "Available: 40 kg", R.drawable.banana),
        Product("Watermelon", "₱40/kg", "Available: 15 kg", R.drawable.watermelon),
        Product("Apple", "₱60/kg", "Available: 10 kg", R.drawable.apple)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Browse Products") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = EcoGreen,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = EcoGreen) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "© 2025 EcoFruitHub",
                        color = Color.White,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products) { product ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // 🖼 Product Image
                        Image(
                            painter = painterResource(id = product.imageRes),
                            contentDescription = product.name,
                            modifier = Modifier
                                .size(60.dp)
                                .padding(end = 16.dp)
                        )

                        // 🏷 Product Details
                        Column(modifier = Modifier.weight(1f)) {
                            Text(product.name, fontWeight = FontWeight.Bold)
                            Text(product.price, color = Color.Gray)
                            Text(product.quantity, color = EcoGreen, fontWeight = FontWeight.Medium)
                        }

                        // 🛒 Add Button
                        Button(
                            onClick = { /* TODO: Add to Cart */ },
                            colors = ButtonDefaults.buttonColors(containerColor = EcoGreen)
                        ) {
                            Text("Add", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun BrowseProductScreenPreview() {
    val navController = rememberNavController()
    BrowseProductsScreen(navController)
}