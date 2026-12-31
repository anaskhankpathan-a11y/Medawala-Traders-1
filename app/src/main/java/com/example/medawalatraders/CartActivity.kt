package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.CartAdapter
import com.example.medawalatraders.model.CartItem
import com.example.medawalatraders.model.Product
import java.util.Locale

class CartActivity : AppCompatActivity() {

    private lateinit var rvCart: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var tvSubtotal: TextView
    private lateinit var tvToPay: TextView
    private lateinit var tvBottomTotal: TextView
    private lateinit var tvCountHeader: TextView
    private lateinit var llEmptyCart: View
    private lateinit var scrollContent: View
    private lateinit var bottomBar: View

    private val cartList = mutableListOf(
        CartItem(1, Product(1, 4, "Rice", null, null, "Premium Basmati Rice 5kg", "Pure basmati rice", "5 kg", 450.0, 420.0, 100.0, ""), 1),
        CartItem(2, Product(2, 4, "Wheat", null, null, "Fresh Whole Wheat Flour (Atta)", "100% Chakki Fresh", "10 kg", 380.0, 360.0, 50.0, ""), 1),
        CartItem(3, Product(3, 4, "Oil", null, null, "Refined Sunflower Oil 1L", "Healthy cooking oil", "1 L", 140.0, 130.0, 80.0, ""), 2)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        rvCart = findViewById(R.id.rvCartItems)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvToPay = findViewById(R.id.tvToPayAmount)
        tvBottomTotal = findViewById(R.id.tvTotalBottomPrice)
        tvCountHeader = findViewById(R.id.tvCartCountHeader)
        llEmptyCart = findViewById(R.id.llEmptyCart)
        scrollContent = findViewById(R.id.scrollCartContent)
        bottomBar = findViewById(R.id.bottomCheckoutBar)

        rvCart.layoutManager = LinearLayoutManager(this)

        cartAdapter = CartAdapter(
            cartList,
            onQuantityChanged = { item, qty ->
                recalculateTotal()
            },
            onItemRemoved = { item ->
                recalculateTotal()
            }
        )
        rvCart.adapter = cartAdapter

        recalculateTotal()

        findViewById<ImageView>(R.id.btnBackCart).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnExploreProducts).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnProceedCheckout).setOnClickListener {
            val total = calculateSubtotal()
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", total)
            startActivity(intent)
        }
    }

    private fun calculateSubtotal(): Double {
        return cartList.sumOf { it.product.retailPrice * it.quantity }
    }

    private fun recalculateTotal() {
        if (cartList.isEmpty()) {
            llEmptyCart.visibility = View.VISIBLE
            scrollContent.visibility = View.GONE
            bottomBar.visibility = View.GONE
            tvCountHeader.text = "0 Items"
        } else {
            llEmptyCart.visibility = View.GONE
            scrollContent.visibility = View.VISIBLE
            bottomBar.visibility = View.VISIBLE

            val subtotal = calculateSubtotal()
            val discount = 25.0
            val total = (subtotal - discount).coerceAtLeast(0.0)

            tvSubtotal.text = String.format(Locale.getDefault(), "₹%.2f", subtotal)
            tvToPay.text = String.format(Locale.getDefault(), "₹%.2f", total)
            tvBottomTotal.text = String.format(Locale.getDefault(), "₹%.2f", total)
            tvCountHeader.text = "${cartList.size} Items"
        }
    }
}
