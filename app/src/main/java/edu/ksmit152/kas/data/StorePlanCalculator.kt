package edu.ksmit152.kas.data
import edu.ksmit152.kas.data.model.GroceryItem
import edu.ksmit152.kas.data.model.StorePlan
import edu.ksmit152.kas.data.source.StoreData

object StorePlanCalculator {

    fun calculatePlans(
        shoppingList: List<String>
    ): List<StorePlan> {

        return StoreData.stores.map { store ->

            // Match the user's items with this store's inventory
            val storeInventory = store.items.associateBy {
                it.name.lowercase()
            }

            // Find prices for the selected grocery items
            val purchasedItems = shoppingList.mapNotNull { item ->
                storeInventory[item.lowercase()]
            }

            // Find items that this store does not carry
            val missingItems = shoppingList.filter { item ->
                !storeInventory.containsKey(item.lowercase())
            }

            // Calculate grocery subtotal
            val groceryTotal = purchasedItems.sumOf {
                it.price
            }

            // Add estimated transportation cost
            val totalCost = groceryTotal +
                    store.estimatedTravelCost

            StorePlan(
                store = store,
                purchasedItems = purchasedItems,
                groceryTotal = groceryTotal,
                travelCost = store.estimatedTravelCost,
                totalCost = totalCost,
                missingItems = missingItems
            )

        }
            // Only rank stores that have every requested item
            .filter { it.missingItems.isEmpty() }
            .sortedBy { it.totalCost }
    }
}