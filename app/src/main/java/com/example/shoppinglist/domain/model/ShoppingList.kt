package com.example.shoppinglist.domain.model

data class ShoppingList(
    val id: Long,
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)
