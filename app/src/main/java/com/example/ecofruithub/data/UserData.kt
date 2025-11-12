package com.example.ecofruithub.data

data class User(
    val email: String,
    val password: String,
    val role: String
)

// Simple dummy users for testing
val dummyUsers = listOf(
    User("seller@ecofruit.com", "1234", "Seller"),
    User("customer@ecofruit.com", "1234", "Customer")
)
