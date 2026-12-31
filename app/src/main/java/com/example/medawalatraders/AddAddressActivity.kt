package com.example.medawalatraders

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddAddressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_address)

        val isEdit = intent.getBooleanExtra("IS_EDIT", false)
        val tvTitle = findViewById<TextView>(R.id.tvAddAddressTitle)
        val etName = findViewById<EditText>(R.id.etFullName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etStreet = findViewById<EditText>(R.id.etStreet)
        val etCity = findViewById<EditText>(R.id.etCity)
        val etPincode = findViewById<EditText>(R.id.etPincode)

        if (isEdit) {
            tvTitle.text = "Edit Address"
            etName.setText(intent.getStringExtra("NAME") ?: "")
            etPhone.setText(intent.getStringExtra("PHONE") ?: "")
            etStreet.setText(intent.getStringExtra("STREET") ?: "")
            etCity.setText(intent.getStringExtra("CITY") ?: "")
            etPincode.setText(intent.getStringExtra("PINCODE") ?: "")
        }

        findViewById<ImageView>(R.id.btnBackAddAddress).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnSaveAddress).setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val street = etStreet.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || street.isEmpty()) {
                Toast.makeText(this, "Please fill in all address details", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, if (isEdit) "Address updated!" else "Address saved successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
