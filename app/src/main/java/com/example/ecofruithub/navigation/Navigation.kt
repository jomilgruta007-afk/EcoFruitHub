package com.example.ecofruithub.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ecofruithub.screens.auth.LoginScreen
import com.example.ecofruithub.screens.auth.SignupScreen
import com.example.ecofruithub.screens.customer.CustomerScreen
import com.example.ecofruithub.screens.seller.SellerScreen
import com.example.ecofruithub.screens.seller.AddProductScreen
import com.example.ecofruithub.screens.seller.OrdersScreen
import com.example.ecofruithub.screens.seller.StoreInfoScreen
import com.example.ecofruithub.screens.customer.BrowseProductsScreen
import com.example.ecofruithub.screens.customer.MyOrdersScreen
import com.example.ecofruithub.screens.customer.ProfileScreen
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        /** Auth Screens **/
        composable("login") { LoginScreen(navController) }
        composable("signup") { SignupScreen(navController) }

        /** Home Screens **/
        composable("customer_home") { CustomerScreen(navController) }
        composable("seller_home") { SellerScreen(navController) }

        /** Seller Dashboard Sub-Screens **/
        composable("addProduct") { AddProductScreen(navController) }
        composable("viewOrders") { OrdersScreen(navController) }
        composable("storeInfo") { StoreInfoScreen(navController) }

        /** Customer Dashboard Sub-Screens **/
        composable("browseProducts") { BrowseProductsScreen(navController) }
        composable("myOrders") { MyOrdersScreen(navController) }
        composable("profile") { ProfileScreen(navController) }


    }
}
