package com.example.medawalatraders

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.OrderStatusAdapter
import com.example.medawalatraders.model.OrderStatusStep

class OrderTrackingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_tracking)

        val orderId = intent.getStringExtra("ORDER_ID") ?: "MT-1045"
        findViewById<TextView>(R.id.tvOrderHeaderTitle).text = "Track Order #$orderId"

        val rvSteps = findViewById<RecyclerView>(R.id.rvTrackingSteps)
        rvSteps.layoutManager = LinearLayoutManager(this)

        val trackingSteps = listOf(
            OrderStatusStep("Order Placed", "Your order has been received by Medawala Traders", "10:30 AM", isCompleted = true, isCurrent = false),
            OrderStatusStep("Order Confirmed", "Verified stock and prices", "10:45 AM", isCompleted = true, isCurrent = false),
            OrderStatusStep("Order Packed", "Items packed hygienically at central store", "01:15 PM", isCompleted = true, isCurrent = false),
            OrderStatusStep("Out for Delivery", "Rider assigned and on the way", "03:40 PM", isCompleted = false, isCurrent = true),
            OrderStatusStep("Delivered", "Delivered to your address", "Expected 05:00 PM", isCompleted = false, isCurrent = false)
        )

        rvSteps.adapter = OrderStatusAdapter(trackingSteps)

        findViewById<ImageView>(R.id.btnBackTracking).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnCallRider).setOnClickListener {
            Toast.makeText(this, "Calling Delivery Partner: +91 9876543210 📞", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnSupport).setOnClickListener {
            Toast.makeText(this, "Connecting to Medawala Support Team... 💬", Toast.LENGTH_SHORT).show()
        }
    }
}
