package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medawalatraders.adapter.AddressAdapter
import com.example.medawalatraders.model.Address

class AddressManagementActivity : AppCompatActivity() {

    private lateinit var rvAddresses: RecyclerView
    private lateinit var addressAdapter: AddressAdapter

    private val addressList = mutableListOf(
        Address(1, "Home", "John Doe", "+91 9876543210", "Shop No. 12, Main Market Road", "City Center", "State", "400001", isDefault = true),
        Address(2, "Shop", "Medawala Store", "+91 9123456789", "Plot 45, Industrial Wholesale Hub", "City South", "State", "400015", isDefault = false)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_address_management)

        rvAddresses = findViewById(R.id.rvAddresses)
        rvAddresses.layoutManager = LinearLayoutManager(this)

        addressAdapter = AddressAdapter(
            addressList,
            selectedAddressId = 1,
            onAddressSelected = { address ->
                Toast.makeText(this, "Selected Address: ${address.title}", Toast.LENGTH_SHORT).show()
            },
            onEditAddress = { address ->
                val intent = Intent(this, AddAddressActivity::class.java)
                intent.putExtra("IS_EDIT", true)
                intent.putExtra("TITLE", address.title)
                intent.putExtra("NAME", address.fullName)
                intent.putExtra("PHONE", address.phone)
                intent.putExtra("STREET", address.streetAddress)
                intent.putExtra("CITY", address.city)
                intent.putExtra("PINCODE", address.pincode)
                startActivity(intent)
            },
            onDeleteAddress = { address ->
                addressList.remove(address)
                addressAdapter.updateAddresses(addressList)
                Toast.makeText(this, "Address removed", Toast.LENGTH_SHORT).show()
            }
        )

        rvAddresses.adapter = addressAdapter

        findViewById<ImageView>(R.id.btnBackAddress).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnAddAddress).setOnClickListener {
            startActivity(Intent(this, AddAddressActivity::class.java))
        }
    }
}
