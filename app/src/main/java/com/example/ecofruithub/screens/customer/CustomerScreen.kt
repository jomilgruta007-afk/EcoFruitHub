package com.example.ecofruithub.screens.customer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

// 🧩 Data class for product
data class Product(
    val name: String,
    val price: String,
    val imageRes: Int,
    val availableQty: String // new property
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerScreen(navController: NavHostController) {

    val products = remember {
        mutableStateListOf(
            Product("Mango", "₱50/kg", R.drawable.mango, "20 kg available"),
            Product("Banana", "₱30/kg", R.drawable.banana, "35 kg available"),
            Product("Watermelon", "₱40/kg", R.drawable.watermelon, "15 kg available")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EcoFruitHub – Customer Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = EcoGreen,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 🚪 Logout Button
                Button(
                    onClick = {
                        navController.navigate("login") {
                            popUpTo("customer_home") { inclusive = true }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text("Logout", color = Color.White)
                }

                Spacer(Modifier.height(8.dp))

                // Footer
                Text(
                    text = "© 2025 EcoFruitHub",
                    color = Color.Black,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            /** Welcome Card **/
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Welcome, Customer!",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = EcoGreen
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("Name: Jane Doe")
                        Text("Email: jane.doe@example.com")
                    }
                }
            }

            /** Action Buttons **/
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ActionButton(icon = Icons.Default.ShoppingCart, text = "More Products") {
                        navController.navigate("browseProducts")
                    }
                    ActionButton(icon = Icons.Default.List, text = "My Orders") {
                        navController.navigate("myOrders")
                    }
                    ActionButton(icon = Icons.Default.Person, text = "Profile") {
                        navController.navigate("profile")
                    }
                }
            }

            /** Product List **/
            item {
                Text(
                    text = "Available Products",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(Modifier.height(8.dp))
            }

            // 🍎 Product Cards with Available Quantity Display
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

                        // 📋 Product Info
                        Column(modifier = Modifier.weight(1f)) {
                            Text(product.name, fontWeight = FontWeight.Bold)
                            Text(product.price, color = Color.Gray)
                            Text(product.availableQty, color = Color(0xFF388E3C), fontWeight = FontWeight.SemiBold)
                        }

                        // 🛒 Add to Cart Button
                        TextButton(onClick = { /* TODO: Add to Cart */ }) {
                            Text("Add to Cart", color = EcoGreen)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        FilledIconButton(
            onClick = onClick,
            colors = IconButtonDefaults.filledIconButtonColors(containerColor = EcoGreen)
        ) {
            Icon(icon, contentDescription = text, tint = Color.White)
        }
        Spacer(Modifier.height(8.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
    }
}

@Preview(showBackground = true)
@Composable
fun CustomerScreenPreview() {
    val navController = rememberNavController()
    CustomerScreen(navController)
}
