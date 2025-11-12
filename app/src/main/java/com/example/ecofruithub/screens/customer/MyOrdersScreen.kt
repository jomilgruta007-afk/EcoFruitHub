package com.example.ecofruithub.screens.customer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ecofruithub.R
import com.example.ecofruithub.ui.theme.EcoGreen
import androidx.compose.animation.animateContentSize
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreen(navController: NavHostController) {

    // 🧺 Mock Order Data Class
    data class Order(
        val orderId: String,
        val productName: String,
        val price: String,
        val quantity: String,
        val status: String,
        val imageRes: Int,
        val date: String,
        val total: String,
        val deliveryAddress: String
    )

    // 🧾 Mock Orders
    val orders = remember {
        mutableStateListOf(
            Order(
                "#1001", "Mango", "₱50/kg", "3 kg", "Delivered",
                R.drawable.mango, "Oct 15, 2025", "₱150", "123 Green Street, Manila"
            ),
            Order(
                "#1002", "Banana", "₱30/kg", "3 kg", "Pending",
                R.drawable.banana, "Oct 20, 2025", "₱90", "456 Eco Road, Quezon City"
            ),
            Order(
                "#1003", "Watermelon", "₱40/kg", "3 kg", "Cancelled",
                R.drawable.watermelon, "Oct 18, 2025", "₱120", "789 Fruit Ave, Pasig"
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Orders") },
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
                    Text("© 2025 EcoFruitHub", color = Color.White)
                }
            }
        }
    ) { padding ->

        if (orders.isEmpty()) {
            // 🕊 Empty State
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("You have no orders yet.", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            // 📦 Order List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(orders) { order ->

                    // Track expansion state per card
                    var expanded by remember { mutableStateOf(false) }

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateContentSize()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 🖼 Product Image
                                Image(
                                    painter = painterResource(id = order.imageRes),
                                    contentDescription = order.productName,
                                    modifier = Modifier
                                        .size(60.dp)
                                        .padding(end = 12.dp)
                                )

                                // 📋 Basic Info
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(order.productName, fontWeight = FontWeight.Bold)
                                    Text(order.price, color = Color.Gray)
                                    Text("Quantity: ${order.quantity}")
                                    Text(
                                        text = "Status: ${order.status}",
                                        color = when (order.status) {
                                            "Delivered" -> Color(0xFF4CAF50)
                                            "Pending" -> Color(0xFFFFC107)
                                            "Cancelled" -> Color(0xFFF44336)
                                            else -> Color.Gray
                                        },
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                // 📦 Order ID
                                Text(
                                    order.orderId,
                                    color = EcoGreen,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }

                            // 🔽 Expandable Details
                            Spacer(Modifier.height(8.dp))
                            TextButton(
                                onClick = { expanded = !expanded },
                                colors = ButtonDefaults.textButtonColors(contentColor = EcoGreen)
                            ) {
                                Text(if (expanded) "Hide Details ▲" else "View Details ▼")
                            }

                            AnimatedVisibility(
                                visible = expanded,
                                enter = expandVertically(),
                                exit = shrinkVertically()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp)
                                ) {
                                    Divider(color = Color.LightGray)
                                    Spacer(Modifier.height(8.dp))
                                    Text("Order Date: ${order.date}")
                                    Text("Delivery Address: ${order.deliveryAddress}")
                                    Text("Total Amount: ${order.total}", fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(12.dp))

                                    // ❌ Cancel Button for Pending Orders
                                    if (order.status == "Pending") {
                                        Button(
                                            onClick = {
                                                // Mock cancellation: update order status
                                                val index = orders.indexOf(order)
                                                if (index != -1) {
                                                    orders[index] = orders[index].copy(status = "Cancelled")
                                                }
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text("Cancel Order", color = Color.White)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun MyOrdersScreenPreview() {
    val navController = rememberNavController()
    MyOrdersScreen(navController)
}
