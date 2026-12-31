package com.example.medawalatraders

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.NotificationAdapter
import com.example.medawalatraders.model.NotificationItem

class NotificationsActivity : AppCompatActivity() {

    private lateinit var rvNotifs: RecyclerView
    private lateinit var notifAdapter: NotificationAdapter

    private var notifList = mutableListOf(
        NotificationItem(1, "Order Out for Delivery! 🚚", "Your order #MT-1045 is arriving today by 5:00 PM.", "2 hours ago", "ORDER", isRead = false),
        NotificationItem(2, "Udhar / Credit Reminder 💳", "Monthly credit bill statement generated. Outstanding balance: ₹4,250.00.", "1 day ago", "UDHAR", isRead = false),
        NotificationItem(3, "Special Price Drop! 🌾", "Basmati Rice prices reduced by 10% for bulk buyers.", "3 days ago", "PROMO", isRead = true),
        NotificationItem(4, "Order Delivered 🎉", "Order #MT-0982 delivered successfully.", "1 week ago", "ORDER", isRead = true)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        rvNotifs = findViewById(R.id.rvNotifications)
        rvNotifs.layoutManager = LinearLayoutManager(this)

        notifAdapter = NotificationAdapter(
            notifList,
            onNotificationClick = { notif ->
                Toast.makeText(this, "Opened: ${notif.title}", Toast.LENGTH_SHORT).show()
            }
        )

        rvNotifs.adapter = notifAdapter

        findViewById<ImageView>(R.id.btnBackNotif).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.btnMarkAllRead).setOnClickListener {
            notifList.forEach { it.isRead = true }
            notifAdapter.updateNotifications(notifList)
            Toast.makeText(this, "All notifications marked as read", Toast.LENGTH_SHORT).show()
        }
    }
}
