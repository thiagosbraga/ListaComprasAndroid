package com.example.shoppinglist.domain.usecase

import com.example.shoppinglist.domain.model.ShoppingList
import com.example.shoppinglist.domain.repository.ShoppingRepository

class AddShoppingListUseCase(
    private val repository: ShoppingRepository
) {
    suspend operator fun invoke(shoppingList: ShoppingList) {
        // Basic validation can be added here if needed
        if (shoppingList.name.isBlank()) {
            throw IllegalArgumentException("The name of the list cannot be empty.")
        }
        repository.addShoppingList(shoppingList)
    }
}
