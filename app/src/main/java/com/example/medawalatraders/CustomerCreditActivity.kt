package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.CreditTransactionAdapter
import com.example.medawalatraders.model.CreditTransaction

class CustomerCreditActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_credit)

        val rvTransactions = findViewById<RecyclerView>(R.id.rvCreditTransactions)
        rvTransactions.layoutManager = LinearLayoutManager(this)

        val transactionList = listOf(
            CreditTransaction(1, "22 Oct 2024", "Grocery Purchase (Order #MT-1042)", "TXN98124", "DEBIT", 1250.0, 4250.0),
            CreditTransaction(2, "18 Oct 2024", "Bulk Rice Order (Order #MT-1011)", "TXN97901", "DEBIT", 3000.0, 3000.0),
            CreditTransaction(3, "10 Oct 2024", "Udhar Payment via UPI", "PAY44120", "CREDIT", 2500.0, 0.0),
            CreditTransaction(4, "02 Oct 2024", "Wheat & Flour Order (Order #MT-0955)", "TXN96550", "DEBIT", 2500.0, 2500.0)
        )

        rvTransactions.adapter = CreditTransactionAdapter(transactionList)

        findViewById<ImageView>(R.id.btnBackCredit).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnPayDue).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", 4250.0)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnRequestIncrease).setOnClickListener {
            Toast.makeText(this, "Credit limit increase request submitted to admin! 📈", Toast.LENGTH_LONG).show()
        }
    }
}
