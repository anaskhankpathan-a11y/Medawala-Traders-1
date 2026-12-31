
package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.ProductAdapter
import com.example.medawalatraders.model.Product
import com.example.medawalatraders.network.ApiClient
import com.example.medawalatraders.network.ProductResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CustomerHomeActivity : AppCompatActivity() {

    private lateinit var rvProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter

    private lateinit var tvSubcategoryHeading: TextView
    private lateinit var subcategoryScrollView: View

    private var allProducts: List<Product> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_home)

        val sharedPreferences =
            getSharedPreferences("UserPrefs", MODE_PRIVATE)

        val customerName =
            sharedPreferences.getString("name", "Customer")

        findViewById<TextView>(R.id.tvGreeting).text =
            "Hello, $customerName! 👋"

        rvProducts = findViewById(R.id.rvProducts)
        rvProducts.layoutManager = GridLayoutManager(this, 2)

        productAdapter = ProductAdapter(emptyList())
        rvProducts.adapter = productAdapter

        // Subcategory views
        tvSubcategoryHeading =
            findViewById(R.id.tvSubcategoryHeading)

        subcategoryScrollView =
            findViewById(R.id.subcategoryScrollView)

        hideSubcategories()

        // Main category clicks
        findViewById<TextView>(R.id.catGroceries)
            .setOnClickListener {
                showGroceries()
            }

        findViewById<TextView>(R.id.catPersonalCare)
            .setOnClickListener {
                hideSubcategories()
                filterProducts("Personal Care")
            }

        // Grocery subcategory clicks
        findViewById<TextView>(R.id.catRice)
            .setOnClickListener {
                filterProducts("Rice")
            }

        findViewById<TextView>(R.id.catWheat)
            .setOnClickListener {
                filterProducts("Wheat")
            }

        findViewById<TextView>(R.id.catFlour)
            .setOnClickListener {
                filterProducts("Flour")
            }

        // Header Cart click
        findViewById<TextView>(R.id.tvCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        // My Orders click
        findViewById<TextView>(R.id.tvMyOrders).setOnClickListener {
            startActivity(Intent(this, OrderTrackingActivity::class.java))
        }

        // Bottom Navigation
        findViewById<TextView>(R.id.navOrders).setOnClickListener {
            startActivity(Intent(this, OrderTrackingActivity::class.java))
        }

        findViewById<TextView>(R.id.navCategories).setOnClickListener {
            startActivity(Intent(this, CategoriesActivity::class.java))
        }

        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, CustomerCreditActivity::class.java))
        }

        // View All
        findViewById<TextView>(R.id.tvViewAll)
            .setOnClickListener {
                hideSubcategories()
                showAllProducts()
            }

        loadProducts()

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->

            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    private fun loadProducts() {

        ApiClient.apiService.getProducts()
            .enqueue(object : Callback<ProductResponse> {

                override fun onResponse(
                    call: Call<ProductResponse>,
                    response: Response<ProductResponse>
                ) {

                    if (response.isSuccessful) {

                        val productResponse = response.body()

                        if (productResponse != null &&
                            productResponse.success
                        ) {
                            allProducts = productResponse.products
                            showAllProducts()

                        } else {
                            showMessage("Unable to load products.")
                        }

                    } else {
                        showMessage("Server error: ${response.code()}")
                    }
                }

                override fun onFailure(
                    call: Call<ProductResponse>,
                    t: Throwable
                ) {
                    showMessage("Connection failed: ${t.message}")
                }
            })
    }

    // Display grocery subcategories and grocery products
    private fun showGroceries() {

        tvSubcategoryHeading.visibility = View.VISIBLE
        subcategoryScrollView.visibility = View.VISIBLE

        val groceryProducts = allProducts.filter {
            it.parentId == 4
        }

        productAdapter.updateProducts(groceryProducts)

        if (groceryProducts.isEmpty()) {
            showMessage("No grocery products available yet.")
        }
    }

    // Hide grocery subcategories
    private fun hideSubcategories() {

        tvSubcategoryHeading.visibility = View.GONE
        subcategoryScrollView.visibility = View.GONE
    }

    // Filter products by selected subcategory or main category
    private fun filterProducts(category: String) {

        val filteredProducts = allProducts.filter {
            it.categoryName.equals(category, ignoreCase = true)
        }

        productAdapter.updateProducts(filteredProducts)

        if (filteredProducts.isEmpty()) {
            showMessage("No products available in $category.")
        }
    }

    // Display all products
    private fun showAllProducts() {
        productAdapter.updateProducts(allProducts)
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
