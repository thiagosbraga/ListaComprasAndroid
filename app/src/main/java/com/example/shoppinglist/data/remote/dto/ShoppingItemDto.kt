package com.example.shoppinglist.data.remote.dto

data class ShoppingItemDto(
    val id: Long,
    val listId: Long,
    val name: String,
    val quantity: String,
    val isPurchased: Boolean
)
