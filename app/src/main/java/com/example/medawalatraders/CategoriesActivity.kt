package com.example.medawalatraders

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medawalatraders.databinding.ActivityCategoriesBinding

class CategoriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCategoriesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCategoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategoryClicks()
    }

    private fun setupCategoryClicks() {

        binding.catGroceries.setOnClickListener {
            binding.tvSubcategoryHeading.visibility = TextView.VISIBLE
            binding.subcategoryContainer.visibility = TextView.VISIBLE

            binding.tvCategoryProductMessage.text =
                "Choose Rice, Wheat or Flour to explore products."
        }

        binding.catPersonalCare.setOnClickListener {
            binding.tvSubcategoryHeading.visibility = TextView.GONE
            binding.subcategoryContainer.visibility = TextView.GONE

            binding.tvCategoryProductMessage.text =
                "Explore our Personal Care products."

            Toast.makeText(
                this,
                "Personal Care selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.catRice.setOnClickListener {
            showSubcategory("Rice")
        }

        binding.catWheat.setOnClickListener {
            showSubcategory("Wheat")
        }

        binding.catFlour.setOnClickListener {
            showSubcategory("Flour")
        }
    }

    private fun showSubcategory(category: String) {
        binding.tvCategoryProductMessage.text =
            "$category products will appear here."

        Toast.makeText(
            this,
            "$category selected",
            Toast.LENGTH_SHORT
        ).show()
    }
}
