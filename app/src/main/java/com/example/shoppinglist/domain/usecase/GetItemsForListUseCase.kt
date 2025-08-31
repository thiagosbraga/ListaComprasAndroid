package com.example.shoppinglist.domain.usecase

import com.example.shoppinglist.domain.model.ShoppingItem
import com.example.shoppinglist.domain.repository.ShoppingRepository
import kotlinx.coroutines.flow.Flow

class GetItemsForListUseCase(
    private val repository: ShoppingRepository
) {
    operator fun invoke(listId: Long): Flow<List<ShoppingItem>> {
        return repository.getItemsForList(listId)
    }
}
