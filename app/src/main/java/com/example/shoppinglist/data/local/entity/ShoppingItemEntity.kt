package com.example.shoppinglist.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.shoppinglist.domain.model.ShoppingItem

@Entity(
    tableName = "shopping_items",
    foreignKeys = [
        ForeignKey(
            entity = ShoppingListEntity::class,
            parentColumns = ["id"],
            childColumns = ["listId"],
            onDelete = ForeignKey.CASCADE // If a list is deleted, its items are also deleted.
        )
    ]
)
data class ShoppingItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val listId: Long,
    val name: String,
    val quantity: String,
    val isPurchased: Boolean
) {
    fun toShoppingItem(): ShoppingItem {
        return ShoppingItem(
            id = id,
            listId = listId,
            name = name,
            quantity = quantity,
            isPurchased = isPurchased
        )
    }
}

fun ShoppingItem.toEntity(): ShoppingItemEntity {
    return ShoppingItemEntity(
        id = if (id > 0) id else 0,
        listId = listId,
        name = name,
        quantity = quantity,
        isPurchased = isPurchased
    )
}
