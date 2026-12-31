package com.example.medawalatraders.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.R
import com.example.medawalatraders.model.OrderStatusStep

class OrderStatusAdapter(
    private var steps: List<OrderStatusStep>
) : RecyclerView.Adapter<OrderStatusAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val vTop: View = itemView.findViewById(R.id.vTimelineTop)
        val vIndicator: View = itemView.findViewById(R.id.vStatusIndicator)
        val vBottom: View = itemView.findViewById(R.id.vTimelineBottom)
        val tvTitle: TextView = itemView.findViewById(R.id.tvStepTitle)
        val tvDesc: TextView = itemView.findViewById(R.id.tvStepDescription)
        val tvTime: TextView = itemView.findViewById(R.id.tvStepTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_status, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val step = steps[position]

        holder.tvTitle.text = step.title
        holder.tvDesc.text = step.description
        holder.tvTime.text = step.timestamp

        holder.vTop.visibility = if (position == 0) View.INVISIBLE else View.VISIBLE
        holder.vBottom.visibility = if (position == steps.size - 1) View.INVISIBLE else View.VISIBLE

        val activeColor = Color.parseColor("#16834A")
        val inactiveColor = Color.parseColor("#CCCCCC")

        if (step.isCompleted || step.isCurrent) {
            holder.vIndicator.setBackgroundColor(activeColor)
            holder.vTop.setBackgroundColor(activeColor)
            holder.vBottom.setBackgroundColor(if (step.isCompleted) activeColor else inactiveColor)
            holder.tvTitle.setTextColor(activeColor)
        } else {
            holder.vIndicator.setBackgroundColor(inactiveColor)
            holder.vTop.setBackgroundColor(inactiveColor)
            holder.vBottom.setBackgroundColor(inactiveColor)
            holder.tvTitle.setTextColor(Color.parseColor("#888888"))
        }
    }

    override fun getItemCount(): Int = steps.size
}
