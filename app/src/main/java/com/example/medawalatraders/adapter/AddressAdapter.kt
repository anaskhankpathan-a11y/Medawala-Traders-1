package com.example.medawalatraders.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.R
import com.example.medawalatraders.model.Address

class AddressAdapter(
    private var addresses: List<Address>,
    private var selectedAddressId: Int = -1,
    private val onAddressSelected: (Address) -> Unit,
    private val onEditAddress: (Address) -> Unit,
    private val onDeleteAddress: (Address) -> Unit
) : RecyclerView.Adapter<AddressAdapter.AddressViewHolder>() {

    class AddressViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardAddress: com.google.android.material.card.MaterialCardView = itemView.findViewById(R.id.cardAddress)
        val rbSelect: RadioButton = itemView.findViewById(R.id.rbSelectAddress)
        val tvTitle: TextView = itemView.findViewById(R.id.tvAddressTitle)
        val tvDefaultBadge: TextView = itemView.findViewById(R.id.tvDefaultBadge)
        val tvName: TextView = itemView.findViewById(R.id.tvAddressName)
        val tvDetails: TextView = itemView.findViewById(R.id.tvAddressDetails)
        val tvPhone: TextView = itemView.findViewById(R.id.tvAddressPhone)
        val btnEdit: ImageView = itemView.findViewById(R.id.btnEditAddress)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDeleteAddress)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_address, parent, false)
        return AddressViewHolder(view)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        val address = addresses[position]
        val isSelected = address.id == selectedAddressId

        holder.tvTitle.text = address.title
        holder.tvName.text = address.fullName
        holder.tvDetails.text = "${address.streetAddress}, ${address.city}, ${address.state} - ${address.pincode}"
        holder.tvPhone.text = "Phone: ${address.phone}"
        holder.tvDefaultBadge.visibility = if (address.isDefault) View.VISIBLE else View.GONE
        holder.rbSelect.isChecked = isSelected

        if (isSelected) {
            holder.cardAddress.strokeColor = Color.parseColor("#16834A")
            holder.cardAddress.strokeWidth = 4
        } else {
            holder.cardAddress.strokeColor = Color.parseColor("#E0E0E0")
            holder.cardAddress.strokeWidth = 2
        }

        val clickListener = View.OnClickListener {
            val oldId = selectedAddressId
            selectedAddressId = address.id
            notifyDataSetChanged()
            onAddressSelected(address)
        }

        holder.itemView.setOnClickListener(clickListener)
        holder.rbSelect.setOnClickListener(clickListener)
        holder.btnEdit.setOnClickListener { onEditAddress(address) }
        holder.btnDelete.setOnClickListener { onDeleteAddress(address) }
    }

    override fun getItemCount(): Int = addresses.size

    fun updateAddresses(newAddresses: List<Address>, selectedId: Int = selectedAddressId) {
        addresses = newAddresses
        selectedAddressId = if (selectedId != -1) selectedId else (newAddresses.firstOrNull()?.id ?: -1)
        notifyDataSetChanged()
    }
}
