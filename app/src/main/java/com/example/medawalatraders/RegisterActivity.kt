package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import com.example.medawalatraders.databinding.ActivityRegisterBinding
import com.example.medawalatraders.network.ApiClient
import com.example.medawalatraders.network.BasicResponse
import com.example.medawalatraders.network.RegisterRequest
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Format Login text
        val loginText =
            "Already have an account? <font color='#244B35'><b>Login</b></font>"

        binding.tvRegister.text = HtmlCompat.fromHtml(
            loginText,
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        // Register button click
        binding.btnRegister.setOnClickListener {

            val name = binding.etName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword =
                binding.etConfirmPassword.text.toString()

            // Validate name
            if (name.isEmpty()) {
                binding.etName.error = "Please enter your name"
                return@setOnClickListener
            }

            // Validate phone
            if (!phone.matches(Regex("^[0-9]{10}$"))) {
                binding.etPhone.error =
                    "Enter a valid 10-digit mobile number"
                return@setOnClickListener
            }

            // Validate email
            if (email.isEmpty()) {
                binding.etEmail.error = "Please enter your email"
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.etEmail.error = "Enter a valid email"
                return@setOnClickListener
            }

            // Validate password
            if (password.length < 6) {
                binding.etPassword.error =
                    "Password must contain at least 6 characters"
                return@setOnClickListener
            }

            // Confirm password
            if (confirmPassword != password) {
                binding.etConfirmPassword.error =
                    "Passwords do not match"
                return@setOnClickListener
            }

            // Prepare registration request
            val request = RegisterRequest(
                fullName = name,
                email = email,
                phone = phone,
                password = password
            )

            // Debug logs (never log passwords)
            Log.d("REGISTER_DEBUG", "Name: $name")
            Log.d("REGISTER_DEBUG", "Email: $email")
            Log.d("REGISTER_DEBUG", "Phone: $phone")

            // Disable button to prevent duplicate requests
            binding.btnRegister.isEnabled = false

            // Send registration request to PHP backend
            ApiClient.apiService.register(request)
                .enqueue(object : Callback<BasicResponse> {

                    override fun onResponse(
                        call: Call<BasicResponse>,
                        response: Response<BasicResponse>
                    ) {
                        binding.btnRegister.isEnabled = true

                        Log.d(
                            "REGISTER_DEBUG",
                            "HTTP Status: ${response.code()}"
                        )

                        Log.d(
                            "REGISTER_DEBUG",
                            "Response: ${response.body()}"
                        )

                        if (response.isSuccessful &&
                            response.body()?.success == true
                        ) {

                            Toast.makeText(
                                this@RegisterActivity,
                                "Registration successful!",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Navigate to Login screen
                            val intent = Intent(
                                this@RegisterActivity,
                                LoginActivity::class.java
                            )

                            startActivity(intent)
                            finish()

                        } else {

                            val errorMessage =
                                response.errorBody()?.string()
                                    ?: response.body()?.message
                                    ?: "Unknown registration error"

                            Log.e(
                                "REGISTER_DEBUG",
                                "Registration failed: $errorMessage"
                            )

                            Toast.makeText(
                                this@RegisterActivity,
                                errorMessage,
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<BasicResponse>,
                        t: Throwable
                    ) {
                        binding.btnRegister.isEnabled = true

                        Log.e(
                            "REGISTER_DEBUG",
                            "Network failure",
                            t
                        )

                        Toast.makeText(
                            this@RegisterActivity,
                            "Network error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }

        // Navigate to Login screen
        binding.tvRegister.setOnClickListener {

            val intent = Intent(
                this@RegisterActivity,
                LoginActivity::class.java
            )

            startActivity(intent)
        }
    }
}
