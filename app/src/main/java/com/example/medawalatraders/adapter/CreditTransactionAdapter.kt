package com.example.medawalatraders.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.R
import com.example.medawalatraders.model.CreditTransaction
import java.util.Locale

class CreditTransactionAdapter(
    private var transactions: List<CreditTransaction>
) : RecyclerView.Adapter<CreditTransactionAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDesc: TextView = itemView.findViewById(R.id.tvTxnDesc)
        val tvDateRef: TextView = itemView.findViewById(R.id.tvTxnDateRef)
        val tvRunningBalance: TextView = itemView.findViewById(R.id.tvRunningBalance)
        val tvAmount: TextView = itemView.findViewById(R.id.tvTxnAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_credit_transaction, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val txn = transactions[position]

        holder.tvDesc.text = txn.description
        holder.tvDateRef.text = "${txn.date} | Ref: ${txn.referenceId}"
        holder.tvRunningBalance.text = String.format(Locale.getDefault(), "Due Balance: ₹%.2f", txn.runningBalance)

        if (txn.type == "DEBIT") {
            holder.tvAmount.text = String.format(Locale.getDefault(), "+ ₹%.2f", txn.amount)
            holder.tvAmount.setTextColor(Color.parseColor("#D32F2F"))
        } else {
            holder.tvAmount.text = String.format(Locale.getDefault(), "- ₹%.2f", txn.amount)
            holder.tvAmount.setTextColor(Color.parseColor("#16834A"))
        }
    }

    override fun getItemCount(): Int = transactions.size

    fun updateTransactions(newList: List<CreditTransaction>) {
        transactions = newList
        notifyDataSetChanged()
    }
}
