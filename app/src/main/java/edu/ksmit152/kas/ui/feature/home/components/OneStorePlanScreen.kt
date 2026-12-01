

package edu.ksmit152.kas.ui.feature.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.ksmit152.kas.data.StorePlanCalculator
import edu.ksmit152.kas.data.model.StorePlan
import java.util.Locale

private val Cream = Color(0xFFFAF5EA)
private val Purple = Color(0xFF501B63)
private val Lavender = Color(0xFFAA91B2)
private val DarkText = Color(0xFF251D27)
private val Border = Color(0xFFE5DED4)

@Composable
fun OneStorePlanScreen(
    groceryItems: List<String>,
    onChoosePlan: (StorePlan) -> Unit,
    onBack: () -> Unit
) {

    val plans = remember(groceryItems) {
        StorePlanCalculator.calculatePlans(groceryItems)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {


        TextButton(onClick = onBack) {
            Text(
                text = "← Back to Shopping List",
                color = Purple
            )
        }


        Text(
            text = "Your One Store Plan",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Text(
            text = "Compare the total cost of your groceries",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (plans.isEmpty()) {

            Text(
                text = "No stores have all your selected items.",
                color = DarkText,
                fontSize = 16.sp
            )

        } else {

            plans.take(3).forEachIndexed { index, plan ->

                StorePlanCard(
                    plan = plan,
                    rank = index + 1,
                    onChoosePlan = onChoosePlan
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun StorePlanCard(
    plan: StorePlan,
    rank: Int,
    onChoosePlan: (StorePlan) -> Unit
) {

    var expanded by remember {
        mutableStateOf(rank == 1)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        border = BorderStroke(
            if (rank == 1) 2.dp else 1.dp,
            if (rank == 1) Purple else Border
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = if (rank == 1)
                    "BEST VALUE"
                else
                    "TOP $rank",
                color = Purple,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = plan.store.name,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Text(
                text = plan.store.address,
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = formatPrice(plan.totalCost),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Purple
            )


            TextButton(
                onClick = { expanded = !expanded }
            ) {

                Text(
                    text = if (expanded)
                        "Show less"
                    else
                        "View details",
                    color = Purple
                )

                Icon(
                    imageVector = if (expanded)
                        Icons.Default.KeyboardArrowUp
                    else
                        Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Purple
                )
            }

            if (expanded) {

                HorizontalDivider(color = Border)

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Your Grocery Items",
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(modifier = Modifier.height(8.dp))

                plan.purchasedItems.forEach { item ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = item.name,
                            color = DarkText
                        )

                        Text(
                            text = formatPrice(item.price),
                            fontWeight = FontWeight.Medium,
                            color = DarkText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                HorizontalDivider(color = Border)

                Spacer(modifier = Modifier.height(8.dp))

                PriceRow(
                    label = "Grocery subtotal",
                    amount = plan.groceryTotal
                )

                PriceRow(
                    label = "Estimated travel",
                    amount = plan.travelCost
                )

                HorizontalDivider(color = Border)

                PriceRow(
                    label = "Total cost",
                    amount = plan.totalCost,
                    isTotal = true
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        onChoosePlan(plan)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text(
                        text = "Choose This Plan",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun PriceRow(
    label: String,
    amount: Double,
    isTotal: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = DarkText,
            fontWeight = if (isTotal)
                FontWeight.Bold
            else
                FontWeight.Normal
        )

        Text(
            text = formatPrice(amount),
            color = if (isTotal) Purple else DarkText,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun formatPrice(amount: Double): String {
    return String.format(Locale.US, "$%.2f", amount)
}
