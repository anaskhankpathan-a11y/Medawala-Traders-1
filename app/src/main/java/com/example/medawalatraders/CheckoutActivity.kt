package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class CheckoutActivity : AppCompatActivity() {

    private var totalAmount = 970.0
    private var selectedPaymentMethod = "Cash on Delivery"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 970.0)

        val tvTotal = findViewById<TextView>(R.id.tvCheckoutTotal)
        val tvBottomTotal = findViewById<TextView>(R.id.tvPlaceOrderPrice)
        val tvPayLabel = findViewById<TextView>(R.id.tvSelectedPaymentLabel)
        val rgPayment = findViewById<RadioGroup>(R.id.rgPaymentMethod)

        val formattedTotal = String.format(Locale.getDefault(), "₹%.2f", totalAmount)
        tvTotal.text = formattedTotal
        tvBottomTotal.text = formattedTotal

        rgPayment.setOnCheckedChangeListener { _, checkedId ->
            selectedPaymentMethod = when (checkedId) {
                R.id.rbUdharCredit -> "Udhar / Customer Credit"
                R.id.rbOnlineUPI -> "Online UPI Payment"
                else -> "Cash on Delivery"
            }
            tvPayLabel.text = "Pay via $selectedPaymentMethod"
        }

        findViewById<ImageView>(R.id.btnBackCheckout).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.btnChangeAddress).setOnClickListener {
            startActivity(Intent(this, AddressManagementActivity::class.java))
        }

        findViewById<Button>(R.id.btnPlaceOrder).setOnClickListener {
            if (selectedPaymentMethod == "Online UPI Payment") {
                val intent = Intent(this, PaymentActivity::class.java)
                intent.putExtra("TOTAL_AMOUNT", totalAmount)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Order placed successfully! 🎉 Mode: $selectedPaymentMethod", Toast.LENGTH_LONG).show()
                val intent = Intent(this, OrderTrackingActivity::class.java)
                intent.putExtra("ORDER_ID", "MT-1045")
                startActivity(intent)
                finish()
            }
        }
    }
}
