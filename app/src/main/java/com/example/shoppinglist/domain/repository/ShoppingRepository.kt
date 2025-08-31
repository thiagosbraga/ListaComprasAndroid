package com.example.shoppinglist.domain.repository

import com.example.shoppinglist.domain.model.ShoppingItem
import com.example.shoppinglist.domain.model.ShoppingList
import kotlinx.coroutines.flow.Flow

interface ShoppingRepository {

    fun getShoppingLists(): Flow<List<ShoppingList>>

    suspend fun addShoppingList(shoppingList: ShoppingList)

    fun getItemsForList(listId: Long): Flow<List<ShoppingItem>>

    suspend fun addItem(item: ShoppingItem)

    suspend fun updateItem(item: ShoppingItem)

    suspend fun deleteItem(item: ShoppingItem)

    suspend fun deleteShoppingList(listId: Long)
}
