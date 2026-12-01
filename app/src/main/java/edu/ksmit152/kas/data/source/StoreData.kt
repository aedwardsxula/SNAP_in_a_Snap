package edu.ksmit152.kas.data.source
import edu.ksmit152.kas.data.model.GroceryItem
import edu.ksmit152.kas.data.model.Store


object StoreData {
    val bayouFreshItems = listOf(

        // Fruits
        GroceryItem("Bananas", 1.49, "Fresh bananas", "Fruits"),
        GroceryItem("Apples", 3.99, "Fresh apples", "Fruits"),
        GroceryItem("Oranges", 4.29, "Fresh oranges", "Fruits"),
        GroceryItem("Strawberries", 3.49, "Fresh strawberries", "Fruits"),
        GroceryItem("Grapes", 4.99, "Fresh grapes", "Fruits"),

        // Vegetables
        GroceryItem("Carrots", 1.29, "Fresh carrots", "Vegetables"),
        GroceryItem("Broccoli", 2.49, "Fresh broccoli", "Vegetables"),
        GroceryItem("Spinach", 2.99, "Fresh spinach", "Vegetables"),
        GroceryItem("Potatoes", 4.49, "Fresh potatoes", "Vegetables"),
        GroceryItem("Tomatoes", 2.79, "Fresh tomatoes", "Vegetables"),

        // Meat & Protein
        GroceryItem("Chicken Breast", 8.99, "Fresh chicken", "Meat & Protein"),
        GroceryItem("Ground Beef", 6.49, "Ground beef", "Meat & Protein"),
        GroceryItem("Ground Turkey", 5.49, "Ground turkey", "Meat & Protein"),
        GroceryItem("Canned Tuna", 1.19, "Tuna in a can", "Meat & Protein"),
        GroceryItem("Black Beans", 0.99, "Canned black beans", "Meat & Protein"),

        // Dairy & Eggs
        GroceryItem("Whole Milk", 3.79, "Whole milk", "Dairy & Eggs"),
        GroceryItem("Large Eggs", 3.49, "12 large eggs", "Dairy & Eggs"),
        GroceryItem("Cheddar Cheese", 2.99, "Shredded cheese", "Dairy & Eggs"),
        GroceryItem("Greek Yogurt", 4.49, "Plain yogurt", "Dairy & Eggs"),
        GroceryItem("Butter", 4.29, "Regular butter", "Dairy & Eggs"),

        // Grains & Bread
        GroceryItem("White Rice", 3.49, "White rice", "Grains & Bread"),
        GroceryItem("Brown Rice", 3.99, "Brown rice", "Grains & Bread"),
        GroceryItem("Wheat Bread", 2.49, "Wheat bread", "Grains & Bread"),
        GroceryItem("Pasta", 1.49, "Regular pasta", "Grains & Bread"),
        GroceryItem("Oatmeal", 3.99, "Plain oatmeal", "Grains & Bread"),

        // Snacks & Drinks
        GroceryItem("Peanut Butter", 2.49, "Creamy peanut butter", "Snacks & Drinks"),
        GroceryItem("Popcorn", 2.99, "Regular popcorn", "Snacks & Drinks"),
        GroceryItem("Crackers", 2.79, "Snack crackers", "Snacks & Drinks"),
        GroceryItem("Orange Juice", 3.99, "Orange juice", "Snacks & Drinks"),
        GroceryItem("Apple Juice", 2.99, "Apple juice", "Snacks & Drinks")
    )

    val eastsideDiscountItems = listOf(

        // Fruits
        GroceryItem("Bananas", 1.19, "Fresh bananas", "Fruits"),
        GroceryItem("Apples", 3.49, "Fresh apples", "Fruits"),
        GroceryItem("Oranges", 3.99, "Fresh oranges", "Fruits"),
        GroceryItem("Strawberries", 3.99, "Fresh strawberries", "Fruits"),
        GroceryItem("Grapes", 4.49, "Fresh grapes", "Fruits"),

        // Vegetables
        GroceryItem("Carrots", 0.99, "Fresh carrots", "Vegetables"),
        GroceryItem("Broccoli", 2.29, "Fresh broccoli", "Vegetables"),
        GroceryItem("Spinach", 2.49, "Fresh spinach", "Vegetables"),
        GroceryItem("Potatoes", 3.99, "Fresh potatoes", "Vegetables"),
        GroceryItem("Tomatoes", 2.49, "Fresh tomatoes", "Vegetables"),

        // Meat & Protein
        GroceryItem("Chicken Breast", 8.49, "Fresh chicken", "Meat & Protein"),
        GroceryItem("Ground Beef", 5.99, "Ground beef", "Meat & Protein"),
        GroceryItem("Ground Turkey", 5.99, "Ground turkey", "Meat & Protein"),
        GroceryItem("Canned Tuna", 0.99, "Tuna in a can", "Meat & Protein"),
        GroceryItem("Black Beans", 0.89, "Canned black beans", "Meat & Protein"),

        // Dairy & Eggs
        GroceryItem("Whole Milk", 3.49, "Whole milk", "Dairy & Eggs"),
        GroceryItem("Large Eggs", 2.99, "12 large eggs", "Dairy & Eggs"),
        GroceryItem("Cheddar Cheese", 3.29, "Shredded cheese", "Dairy & Eggs"),
        GroceryItem("Greek Yogurt", 3.99, "Plain yogurt", "Dairy & Eggs"),
        GroceryItem("Butter", 3.99, "Regular butter", "Dairy & Eggs"),

        // Grains & Bread
        GroceryItem("White Rice", 2.99, "White rice", "Grains & Bread"),
        GroceryItem("Brown Rice", 3.49, "Brown rice", "Grains & Bread"),
        GroceryItem("Wheat Bread", 2.29, "Wheat bread", "Grains & Bread"),
        GroceryItem("Pasta", 1.29, "Regular pasta", "Grains & Bread"),
        GroceryItem("Oatmeal", 3.49, "Plain oatmeal", "Grains & Bread"),

        // Snacks & Drinks
        GroceryItem("Peanut Butter", 2.29, "Creamy peanut butter", "Snacks & Drinks"),
        GroceryItem("Popcorn", 2.49, "Regular popcorn", "Snacks & Drinks"),
        GroceryItem("Crackers", 2.49, "Snack crackers", "Snacks & Drinks"),
        GroceryItem("Orange Juice", 3.49, "Orange juice", "Snacks & Drinks"),
        GroceryItem("Apple Juice", 2.79, "Apple juice", "Snacks & Drinks")
    )
    val crescentValueItems = listOf(

        // Fruits
        GroceryItem("Bananas", 1.39, "Fresh bananas", "Fruits"),
        GroceryItem("Apples", 3.79, "Fresh apples", "Fruits"),
        GroceryItem("Oranges", 3.49, "Fresh oranges", "Fruits"),
        GroceryItem("Strawberries", 3.29, "Fresh strawberries", "Fruits"),
        GroceryItem("Grapes", 4.29, "Fresh grapes", "Fruits"),

        // Vegetables
        GroceryItem("Carrots", 1.19, "Fresh carrots", "Vegetables"),
        GroceryItem("Broccoli", 1.99, "Fresh broccoli", "Vegetables"),
        GroceryItem("Spinach", 2.79, "Fresh spinach", "Vegetables"),
        GroceryItem("Potatoes", 3.79, "Fresh potatoes", "Vegetables"),
        GroceryItem("Tomatoes", 2.99, "Fresh tomatoes", "Vegetables"),

        // Meat & Protein
        GroceryItem("Chicken Breast", 9.49, "Fresh chicken", "Meat & Protein"),
        GroceryItem("Ground Beef", 6.29, "Ground beef", "Meat & Protein"),
        GroceryItem("Ground Turkey", 5.29, "Ground turkey", "Meat & Protein"),
        GroceryItem("Canned Tuna", 1.29, "Tuna in a can", "Meat & Protein"),
        GroceryItem("Black Beans", 1.09, "Canned black beans", "Meat & Protein"),

        // Dairy & Eggs
        GroceryItem("Whole Milk", 3.29, "Whole milk", "Dairy & Eggs"),
        GroceryItem("Large Eggs", 3.29, "12 large eggs", "Dairy & Eggs"),
        GroceryItem("Cheddar Cheese", 2.79, "Shredded cheese", "Dairy & Eggs"),
        GroceryItem("Greek Yogurt", 4.29, "Plain yogurt", "Dairy & Eggs"),
        GroceryItem("Butter", 4.49, "Regular butter", "Dairy & Eggs"),

        // Grains & Bread
        GroceryItem("White Rice", 3.29, "White rice", "Grains & Bread"),
        GroceryItem("Brown Rice", 3.79, "Brown rice", "Grains & Bread"),
        GroceryItem("Wheat Bread", 2.69, "Wheat bread", "Grains & Bread"),
        GroceryItem("Pasta", 1.39, "Regular pasta", "Grains & Bread"),
        GroceryItem("Oatmeal", 3.79, "Plain oatmeal", "Grains & Bread"),

        // Snacks & Drinks
        GroceryItem("Peanut Butter", 2.69, "Creamy peanut butter", "Snacks & Drinks"),
        GroceryItem("Popcorn", 2.79, "Regular popcorn", "Snacks & Drinks"),
        GroceryItem("Crackers", 2.99, "Snack crackers", "Snacks & Drinks"),
        GroceryItem("Orange Juice", 3.79, "Orange juice", "Snacks & Drinks"),
        GroceryItem("Apple Juice", 2.49, "Apple juice", "Snacks & Drinks")
    )

    val stores = listOf(

        Store(
            "Bayou Fresh Grocery",
            "2600 St. Claude Ave, New Orleans, LA",
            bayouFreshItems,
            0.21
        ),

        Store(
            "Eastside Discount Grocery",
            "New Orleans, LA",
            eastsideDiscountItems,
            0.23
        ),

        Store(
            "Crescent Value Market",
            "New Orleans, LA",
            crescentValueItems,
            0.16
        )
    )
}