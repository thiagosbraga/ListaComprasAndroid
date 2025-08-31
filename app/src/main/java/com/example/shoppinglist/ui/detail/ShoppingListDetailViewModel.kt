package com.example.shoppinglist.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.domain.model.ShoppingItem
import com.example.shoppinglist.domain.usecase.AddItemUseCase
import com.example.shoppinglist.domain.usecase.DeleteItemUseCase
import com.example.shoppinglist.domain.usecase.GetItemsForListUseCase
import com.example.shoppinglist.domain.usecase.UpdateItemUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ShoppingListDetailUiState(
    val items: List<ShoppingItem> = emptyList(),
    val listName: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class ShoppingListDetailViewModel(
    private val getItemsForListUseCase: GetItemsForListUseCase,
    private val addItemUseCase: AddItemUseCase,
    private val updateItemUseCase: UpdateItemUseCase,
    private val deleteItemUseCase: DeleteItemUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val listId: Long = checkNotNull(savedStateHandle["listId"])
    private val listName: String = checkNotNull(savedStateHandle["listName"])

    private val _uiState = MutableStateFlow(ShoppingListDetailUiState(listName = listName))
    val uiState: StateFlow<ShoppingListDetailUiState> = _uiState.asStateFlow()

    init {
        loadItems()
    }

    private fun loadItems() {
        viewModelScope.launch {
            getItemsForListUseCase(listId)
                .onStart { _uiState.update { it.copy(isLoading = true) } }
                .catch { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                .collect { items ->
                    _uiState.update {
                        it.copy(isLoading = false, items = items)
                    }
                }
        }
    }

    fun addItem(name: String, quantity: String) {
        viewModelScope.launch {
            try {
                val newItem = ShoppingItem(0, listId, name, quantity, isPurchased = false)
                addItemUseCase(newItem)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun toggleItemPurchased(item: ShoppingItem) {
        viewModelScope.launch {
            try {
                updateItemUseCase(item.copy(isPurchased = !item.isPurchased))
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            try {
                deleteItemUseCase(item)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }
}
