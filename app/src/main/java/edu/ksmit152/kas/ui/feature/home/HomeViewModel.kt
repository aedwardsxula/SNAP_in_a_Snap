package edu.ksmit152.kas.ui.feature.home

import androidx.lifecycle.ViewModel
import edu.ksmit152.kas.data.model.CartItem
import edu.ksmit152.kas.data.model.GroceryItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _cart = MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun clearSearchQuery() {
        _searchQuery.value = ""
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