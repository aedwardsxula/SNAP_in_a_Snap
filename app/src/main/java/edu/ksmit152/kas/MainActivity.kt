package edu.ksmit152.kas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import edu.ksmit152.kas.data.StorePlanCalculator
import edu.ksmit152.kas.ui.feature.home.components.OneStorePlanScreen
import edu.ksmit152.kas.ui.theme.KASTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val testShoppingList = listOf(
            "Bananas",
            "Apples",
            "Whole Milk",
            "Large Eggs",
            "Butter"
        )

        val results = StorePlanCalculator.calculatePlans(testShoppingList)

        results.forEachIndexed { index, plan ->
            println("Rank: ${index + 1}")
            println("Store: ${plan.store.name}")
            println("Grocery subtotal: $${plan.groceryTotal}")
            println("Travel cost: $${plan.travelCost}")
            println("Total: $${plan.totalCost}")
            println("----------------------")
        }

        enableEdgeToEdge()
        setContent {
            setContent {
                OneStorePlanScreen(
                    groceryItems = listOf(
                        "Bananas",
                        "Apples",
                        "Whole Milk",
                        "Large Eggs",
                        "Butter"
                    ),
                    onChoosePlan = { selectedPlan ->
                        println("Selected store: ${selectedPlan.store.name}")
                        println("Selected total: ${selectedPlan.totalCost}")
                    },
                    onBack = {
                        println("Back button clicked")
                    }
                )
            }
            KASTheme {

                var selectedItems by remember { mutableStateOf(setOf<Int>()) }
                Scaffold(modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                   GroceryScreen()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KASTheme {
        Greeting("Android")
    }
}