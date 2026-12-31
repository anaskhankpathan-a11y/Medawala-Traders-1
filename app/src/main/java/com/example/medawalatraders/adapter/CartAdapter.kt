package com.example.medawalatraders.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.medawalatraders.R
import com.example.medawalatraders.model.CartItem
import java.util.Locale

class CartAdapter(
    private var cartItems: MutableList<CartItem>,
    private val onQuantityChanged: (CartItem, Int) -> Unit,
    private val onItemRemoved: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.ivCartProduct)
        val productName: TextView = itemView.findViewById(R.id.tvCartProductName)
        val productPrice: TextView = itemView.findViewById(R.id.tvCartProductPrice)
        val productUnit: TextView = itemView.findViewById(R.id.tvCartProductUnit)
        val qtyText: TextView = itemView.findViewById(R.id.tvCartQty)
        val btnIncrease: TextView = itemView.findViewById(R.id.btnIncreaseQty)
        val btnDecrease: TextView = itemView.findViewById(R.id.btnDecreaseQty)
        val btnRemove: ImageView = itemView.findViewById(R.id.btnRemoveCartItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.productName.text = item.product.productName
        holder.productPrice.text = String.format(Locale.getDefault(), "₹%.2f", item.product.retailPrice)
        holder.productUnit.text = item.product.unit
        holder.qtyText.text = item.quantity.toString()

        Glide.with(holder.itemView.context)
            .load(item.product.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.productImage)

        holder.btnIncrease.setOnClickListener {
            val newQty = item.quantity + 1
            item.quantity = newQty
            holder.qtyText.text = newQty.toString()
            onQuantityChanged(item, newQty)
        }

        holder.btnDecrease.setOnClickListener {
            if (item.quantity > 1) {
                val newQty = item.quantity - 1
                item.quantity = newQty
                holder.qtyText.text = newQty.toString()
                onQuantityChanged(item, newQty)
            }
        }

        holder.btnRemove.setOnClickListener {
            val currentPos = holder.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                val removed = cartItems.removeAt(currentPos)
                notifyItemRemoved(currentPos)
                onItemRemoved(removed)
            }
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateItems(newItems: List<CartItem>) {
        cartItems = newItems.toMutableList()
        notifyDataSetChanged()
    }
}
