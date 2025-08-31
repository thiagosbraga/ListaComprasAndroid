package com.example.shoppinglist.data.repository

import com.example.shoppinglist.data.local.ShoppingDao
import com.example.shoppinglist.data.local.entity.toEntity
import com.example.shoppinglist.data.local.entity.toShoppingItem
import com.example.shoppinglist.data.local.entity.toShoppingList
import com.example.shoppinglist.data.remote.ShoppingApi
import com.example.shoppinglist.domain.model.ShoppingItem
import com.example.shoppinglist.domain.model.ShoppingList
import com.example.shoppinglist.domain.repository.ShoppingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ShoppingRepositoryImpl(
    private val dao: ShoppingDao,
    private val api: ShoppingApi // Injected for future use, but not used in this simplified version
) : ShoppingRepository {

    override fun getShoppingLists(): Flow<List<ShoppingList>> {
        return dao.getShoppingLists().map { entities ->
            entities.map { it.toShoppingList() }
        }
    }

    override suspend fun addShoppingList(shoppingList: ShoppingList) {
        dao.insertShoppingList(shoppingList.toEntity())
    }

    override fun getItemsForList(listId: Long): Flow<List<ShoppingItem>> {
        return dao.getItemsForList(listId).map { entities ->
            entities.map { it.toShoppingItem() }
        }
    }

    override suspend fun addItem(item: ShoppingItem) {
        dao.insertItem(item.toEntity())
    }

    override suspend fun updateItem(item: ShoppingItem) {
        dao.updateItem(item.toEntity())
    }

    override suspend fun deleteItem(item: ShoppingItem) {
        dao.deleteItem(item.toEntity())
    }

    override suspend fun deleteShoppingList(listId: Long) {
        dao.deleteShoppingListById(listId)
    }
}
