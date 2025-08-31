package com.example.shoppinglist.domain.usecase

import com.example.shoppinglist.domain.repository.ShoppingRepository

class DeleteShoppingListUseCase(
    private val repository: ShoppingRepository
) {
    suspend operator fun invoke(listId: Long) {
        repository.deleteShoppingList(listId)
    }
}
