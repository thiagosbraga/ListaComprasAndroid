package com.example.shoppinglist.ui.lists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.domain.model.ShoppingList
import com.example.shoppinglist.domain.usecase.AddShoppingListUseCase
import com.example.shoppinglist.domain.usecase.DeleteShoppingListUseCase
import com.example.shoppinglist.domain.usecase.GetShoppingListsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ShoppingListsUiState(
    val lists: List<ShoppingList> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ShoppingListsViewModel(
    private val getShoppingListsUseCase: GetShoppingListsUseCase,
    private val addShoppingListUseCase: AddShoppingListUseCase,
    private val deleteShoppingListUseCase: DeleteShoppingListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ShoppingListsUiState())
    val uiState: StateFlow<ShoppingListsUiState> = _uiState.asStateFlow()

    init {
        loadShoppingLists()
    }

    private fun loadShoppingLists() {
        viewModelScope.launch {
            getShoppingListsUseCase()
                .onStart { _uiState.update { it.copy(isLoading = true) } }
                .catch { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                .collect { lists ->
                    _uiState.update {
                        it.copy(isLoading = false, lists = lists)
                    }
                }
        }
    }

    fun addShoppingList(name: String) {
        viewModelScope.launch {
            try {
                val newList = ShoppingList(id = 0, name = name) // id = 0 for auto-generation
                addShoppingListUseCase(newList)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun deleteShoppingList(listId: Long) {
        viewModelScope.launch {
            try {
                deleteShoppingListUseCase(listId)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }
}
