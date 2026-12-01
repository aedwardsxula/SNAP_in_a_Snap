package edu.ksmit152.kas.data.model

data class Store(
    val name: String,
    val address: String,
    val items: List<GroceryItem>,
    val estimatedTravelCost: Double

)
