package com.example.shoppinglist.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shoppinglist.domain.model.ShoppingList

@Entity(tableName = "shopping_lists")
data class ShoppingListEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val createdAt: Long
) {
    fun toShoppingList(): ShoppingList {
        return ShoppingList(
            id = id,
            name = name,
            createdAt = createdAt
        )
    }
}

fun ShoppingList.toEntity(): ShoppingListEntity {
    return ShoppingListEntity(
        id = if (id > 0) id else 0, // Room handles autogeneration when id is 0
        name = name,
        createdAt = createdAt
    )
}
