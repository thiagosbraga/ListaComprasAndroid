package com.example.shoppinglist.domain.usecase

import com.example.shoppinglist.domain.model.ShoppingItem
import com.example.shoppinglist.domain.repository.ShoppingRepository

class AddItemUseCase(
    private val repository: ShoppingRepository
) {
    suspend operator fun invoke(item: ShoppingItem) {
        if (item.name.isBlank()) {
            throw IllegalArgumentException("Item name cannot be blank.")
        }
        repository.addItem(item)
    }
}
