package com.example.medawalatraders.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.medawalatraders.ProductDetailsActivity
import com.example.medawalatraders.R
import com.example.medawalatraders.model.Product
import java.util.Locale

class ProductAdapter(
    private var productList: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val productImage: ImageView =
            itemView.findViewById(R.id.ivProduct)

        val productName: TextView =
            itemView.findViewById(R.id.tvProductName)

        val productPrice: TextView =
            itemView.findViewById(R.id.tvProductPrice)

        val productUnit: TextView =
            itemView.findViewById(R.id.tvProductUnit)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        val product = productList[position]

        holder.productName.text = product.productName

        holder.productPrice.text =
            String.format(Locale.getDefault(), "₹%.2f", product.retailPrice)

        holder.productUnit.text = product.unit

        Glide.with(holder.itemView.context)
            .load(product.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.productImage)


        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ProductDetailsActivity::class.java).apply {
                putExtra("PRODUCT_ID", product.id)
                putExtra("PRODUCT_NAME", product.productName)
                putExtra("PRODUCT_PRICE", product.retailPrice)
                putExtra("PRODUCT_WHOLESALE_PRICE", product.wholesalePrice)
                putExtra("PRODUCT_UNIT", product.unit)
                putExtra("PRODUCT_CATEGORY", product.categoryName)
                putExtra("PRODUCT_IMAGE", product.imageUrl ?: "")
                putExtra("PRODUCT_DESC", product.description ?: "")
                putExtra("PRODUCT_STOCK", product.stockQuantity)
            }

            context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
        return productList.size
    }

    // Update products whenever a category is selected
    fun updateProducts(newProducts: List<Product>) {
        productList = newProducts
        notifyDataSetChanged()
    }
}
