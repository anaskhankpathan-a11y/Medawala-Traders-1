package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 970.0)
        val tvAmount = findViewById<TextView>(R.id.tvPaymentAmount)
        val etUpi = findViewById<EditText>(R.id.etUpiId)

        tvAmount.text = String.format(Locale.getDefault(), "₹%.2f", totalAmount)

        val processPayment = { provider: String ->
            Toast.makeText(this, "Processing payment via $provider...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, OrderTrackingActivity::class.java)
            intent.putExtra("ORDER_ID", "MT-1045")
            startActivity(intent)
            finish()
        }

        findViewById<ImageView>(R.id.btnBackPayment).setOnClickListener {
            finish()
        }

        findViewById<android.view.View>(R.id.btnGPay).setOnClickListener { processPayment("Google Pay") }
        findViewById<android.view.View>(R.id.btnPhonePe).setOnClickListener { processPayment("PhonePe") }
        findViewById<android.view.View>(R.id.btnPaytm).setOnClickListener { processPayment("Paytm UPI") }

        findViewById<Button>(R.id.btnConfirmPayment).setOnClickListener {
            val upiId = etUpi.text.toString().trim()
            if (upiId.isNotEmpty()) {
                processPayment("UPI ID ($upiId)")
            } else {
                processPayment("Selected Gateway")
            }
        }
    }
}
