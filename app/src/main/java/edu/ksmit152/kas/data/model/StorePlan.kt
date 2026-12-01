package edu.ksmit152.kas.data.model

data class StorePlan(
    val store: Store,
    val purchasedItems: List<GroceryItem>,
    val groceryTotal: Double,
    val travelCost: Double,
    val totalCost: Double,
    val missingItems: List<String>
)