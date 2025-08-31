package com.example.shoppinglist.data.remote.dto

// For now, this can be a simple data class.
// In a real scenario, it would match the JSON response from the server.
data class ShoppingListDto(
    val id: Long,
    val name: String,
    val createdAt: Long
)
