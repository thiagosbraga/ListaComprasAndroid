package com.example.shoppinglist.domain.usecase

import com.example.shoppinglist.domain.model.ShoppingList
import com.example.shoppinglist.domain.repository.ShoppingRepository
import kotlinx.coroutines.flow.Flow

class GetShoppingListsUseCase(
    private val repository: ShoppingRepository
) {
    operator fun invoke(): Flow<List<ShoppingList>> {
        return repository.getShoppingLists()
    }
}
