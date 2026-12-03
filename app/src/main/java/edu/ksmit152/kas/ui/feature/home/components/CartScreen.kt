package edu.ksmit152.kas.ui.feature.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.ksmit152.kas.ui.feature.home.HomeViewModel
import java.util.Locale

@Composable
fun CartScreen(viewModel: HomeViewModel) {

    val cart by viewModel.cart.collectAsState()
    val total = cart.sumOf { it.totalPrice }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "My Cart",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (cart.isEmpty()) {
                Text("Your cart is empty")
            }

            cart.forEach { item ->

                Text(
                    text = item.grocery.name,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    String.format(
                        Locale.US,
                        "$%.2f each",
                        item.grocery.price
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {
                            viewModel.decreaseQuantity(item.grocery)
                        }
                    ) {
                        Text("-")
                    }

                    Text("${item.quantity}")

                    TextButton(
                        onClick = {
                            viewModel.addToCart(item.grocery)
                        }
                    ) {
                        Text("+")
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        String.format(
                            Locale.US,
                            "$%.2f",
                            item.totalPrice
                        )
                    )
                }

                TextButton(
                    onClick = {
                        viewModel.removeFromCart(item.grocery)
                    }
                ) {
                    Text("Remove")
                }

                HorizontalDivider()
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = String.format(
                    Locale.US,
                    "Total: $%.2f",
                    total
                ),
                style = MaterialTheme.typography.titleLarge
            )

            if (cart.isNotEmpty()) {
                OutlinedButton(
                    onClick = { viewModel.clearCart() }
                ) {
                    Text("Clear Cart")
                }
            }
        }
    }
}