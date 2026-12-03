
package edu.ksmit152.kas.data.source

import edu.ksmit152.kas.data.model.GroceryItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object KrogerApi {

    suspend fun searchProducts(term: String): List<GroceryItem> =
        withContext(Dispatchers.IO) {

            val query = URLEncoder.encode(term, "UTF-8")

            val url = URL(
                "http://127.0.0.1:8000/products?term=$query"
            )

            val connection = url.openConnection() as HttpURLConnection

            connection.requestMethod = "GET"
            connection.connectTimeout = 15000
            connection.readTimeout = 45000

            try {
                val response = connection.inputStream
                    .bufferedReader()
                    .use { it.readText() }

                val products = JSONArray(response)
                val groceries = mutableListOf<GroceryItem>()

                for (i in 0 until products.length()) {
                    val product = products.getJSONObject(i)

                    groceries.add(
                        GroceryItem(
                            name = product.getString("name"),
                            price = product.getDouble("price"),
                            description = product.getString("description"),
                            category = product.getString("category")
                        )
                    )
                }

                groceries

            } finally {
                connection.disconnect()
            }
        }
}
