package com.example.medawalatraders.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.R
import com.example.medawalatraders.model.NotificationItem

class NotificationAdapter(
    private var notifications: List<NotificationItem>,
    private val onNotificationClick: (NotificationItem) -> Unit
) : RecyclerView.Adapter<NotificationAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvIcon: TextView = itemView.findViewById(R.id.tvNotificationIcon)
        val tvTitle: TextView = itemView.findViewById(R.id.tvNotifTitle)
        val tvMessage: TextView = itemView.findViewById(R.id.tvNotifMessage)
        val tvTime: TextView = itemView.findViewById(R.id.tvNotifTime)
        val vUnreadDot: View = itemView.findViewById(R.id.vUnreadDot)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val notif = notifications[position]

        holder.tvTitle.text = notif.title
        holder.tvMessage.text = notif.message
        holder.tvTime.text = notif.timestamp
        holder.vUnreadDot.visibility = if (notif.isRead) View.GONE else View.VISIBLE

        holder.tvIcon.text = when (notif.type) {
            "ORDER" -> "📦"
            "UDHAR" -> "💳"
            "PROMO" -> "🏷️"
            else -> "🔔"
        }

        holder.itemView.setOnClickListener {
            notif.isRead = true
            holder.vUnreadDot.visibility = View.GONE
            onNotificationClick(notif)
        }
    }

    override fun getItemCount(): Int = notifications.size

    fun updateNotifications(newList: List<NotificationItem>) {
        notifications = newList
        notifyDataSetChanged()
    }
}
