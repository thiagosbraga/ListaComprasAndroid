package com.example.shoppinglist.domain.model

data class ShoppingItem(
    val id: Long,
    val listId: Long,
    val name: String,
    val quantity: String,
    val isPurchased: Boolean
)
