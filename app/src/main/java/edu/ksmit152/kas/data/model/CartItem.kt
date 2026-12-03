package edu.ksmit152.kas.data.model

data class CartItem(
    val grocery: GroceryItem,
    val quantity: Int = 1
) {
    val totalPrice: Double
        get() = grocery.price * quantity
}