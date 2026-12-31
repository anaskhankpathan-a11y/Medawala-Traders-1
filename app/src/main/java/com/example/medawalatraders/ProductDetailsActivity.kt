package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import java.util.Locale

class ProductDetailsActivity : AppCompatActivity() {

    private var quantity = 1
    private var unitPrice = 120.0
    private var productName = "Product Name"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)

        // Receive intent extras if provided
        productName = intent.getStringExtra("PRODUCT_NAME") ?: "Premium Basmati Rice"
        unitPrice = intent.getDoubleExtra("PRODUCT_PRICE", 120.0)
        val unit = intent.getStringExtra("PRODUCT_UNIT") ?: "1 kg"
        val category = intent.getStringExtra("PRODUCT_CATEGORY") ?: "Grocery"
        val imageUrl = intent.getStringExtra("PRODUCT_IMAGE") ?: ""
        val description = intent.getStringExtra("PRODUCT_DESC") ?: "High quality fresh product sourced directly from verified local suppliers."

        // Bind Views
        val tvName = findViewById<TextView>(R.id.tvProductNameDetail)
        val tvPrice = findViewById<TextView>(R.id.tvRetailPriceDetail)
        val tvUnit = findViewById<TextView>(R.id.tvUnitDetail)
        val tvCategory = findViewById<TextView>(R.id.tvCategoryTag)
        val tvDesc = findViewById<TextView>(R.id.tvDescriptionDetail)
        val ivProduct = findViewById<ImageView>(R.id.ivProductDetail)
        val tvQty = findViewById<TextView>(R.id.tvQtyValue)

        tvName.text = productName
        tvPrice.text = String.format(Locale.getDefault(), "₹%.2f", unitPrice)
        tvUnit.text = "/ $unit"
        tvCategory.text = category
        tvDesc.text = description

        if (imageUrl.isNotEmpty()) {
            Glide.with(this)
                .load(imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(ivProduct)
        }

        // Qty listeners
        findViewById<TextView>(R.id.btnQtyPlus).setOnClickListener {
            quantity++
            tvQty.text = quantity.toString()
        }

        findViewById<TextView>(R.id.btnQtyMinus).setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQty.text = quantity.toString()
            }
        }

        // Navigation actions
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.btnCartToolbar).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<Button>(R.id.btnAddToCart).setOnClickListener {
            Toast.makeText(this, "$quantity x $productName added to Cart! 🛒", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnBuyNow).setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", unitPrice * quantity)
            startActivity(intent)
        }
    }
}
