
package edu.ksmit152.kas.ui.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.ksmit152.kas.data.model.CartItem
import edu.ksmit152.kas.data.model.GroceryItem
import edu.ksmit152.kas.data.source.KrogerApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _groceries =
        MutableStateFlow<List<GroceryItem>>(emptyList())
    val groceries = _groceries.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow("")
    val error = _error.asStateFlow()

    private val _cart =
        MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    init {
        searchGroceries("milk")
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun clearSearchQuery() {
        _searchQuery.value = ""
    }

    fun searchGroceries(term: String = _searchQuery.value) {

        if (_loading.value) return

        viewModelScope.launch {

            _loading.value = true
            _error.value = ""
            _groceries.value = emptyList()

            try {
                _groceries.value = KrogerApi.searchProducts(
                    term.ifBlank { "milk" }
                )

                if (_groceries.value.isEmpty()) {
                    _error.value = "No groceries found"
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = "Unable to load groceries"
            } finally {
                _loading.value = false
            }
        }
    }

    fun addToCart(grocery: GroceryItem) {

        val existingItem = _cart.value.find {
            it.grocery.name == grocery.name
        }

        if (existingItem == null) {
            _cart.value = _cart.value + CartItem(grocery)
        } else {
            _cart.value = _cart.value.map {
                if (it.grocery.name == grocery.name) {
                    it.copy(quantity = it.quantity + 1)
                } else {
                    it
                }
            }
        }
    }

    fun decreaseQuantity(grocery: GroceryItem) {
        _cart.value = _cart.value.map {
            if (it.grocery.name == grocery.name) {
                it.copy(quantity = it.quantity - 1)
            } else {
                it
            }
        }.filter { it.quantity > 0 }
    }

    fun removeFromCart(grocery: GroceryItem) {
        _cart.value = _cart.value.filter {
            it.grocery.name != grocery.name
        }
    }

    fun clearCart() {
        _cart.value = emptyList()
    }

    fun getCartTotal(): Double {
        return _cart.value.sumOf { it.totalPrice }
    }
}
