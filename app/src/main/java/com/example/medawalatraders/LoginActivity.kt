
package com.example.medawalatraders

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import com.example.medawalatraders.databinding.ActivityLoginBinding
import com.example.medawalatraders.network.ApiClient
import com.example.medawalatraders.network.LoginRequest
import com.example.medawalatraders.network.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Format Register text
        val registerText =
            "Don't have an account? <font color='#0066FF'><b>Register</b></font>"

        binding.tvRegister.text = HtmlCompat.fromHtml(
            registerText,
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        // Login button click
        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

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
            if (password.isEmpty()) {
                binding.etPassword.error = "Please enter your password"
                return@setOnClickListener
            }

            if (password.length < 6) {
                binding.etPassword.error =
                    "Password must contain at least 6 characters"
                return@setOnClickListener
            }

            // Prepare login request
            val request = LoginRequest(
                email = email,
                password = password
            )

            // Debug log (never log passwords)
            Log.d("LOGIN_DEBUG", "Login email: $email")

            // Disable button during login
            binding.btnLogin.isEnabled = false

            // Send login request to PHP backend
            ApiClient.apiService.login(request)
                .enqueue(object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        binding.btnLogin.isEnabled = true

                        Log.d(
                            "LOGIN_DEBUG",
                            "HTTP Status: ${response.code()}"
                        )

                        Log.d(
                            "LOGIN_DEBUG",
                            "Response: ${response.body()}"
                        )

                        if (response.isSuccessful &&
                            response.body()?.success == true
                        ) {

                            val user = response.body()?.user

                            if (user == null) {
                                Toast.makeText(
                                    this@LoginActivity,
                                    "Invalid server response",
                                    Toast.LENGTH_LONG
                                ).show()
                                return
                            }

                            // Save basic user information, not password
                            val sharedPreferences =
                                getSharedPreferences(
                                    "UserPrefs",
                                    MODE_PRIVATE
                                )

                            sharedPreferences.edit().apply {
                                putInt("user_id", user.id)
                                putString("name", user.fullName)
                                putString("email", user.email)
                                putString("phone", user.phone)
                                putString("role", user.role)
                                apply()
                            }

                            Toast.makeText(
                                this@LoginActivity,
                                "Login successful!",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Navigate to MainActivity
                            val intent = Intent(
                                this@LoginActivity,
                                CustomerHomeActivity::class.java
                            )

                            intent.flags =
                                Intent.FLAG_ACTIVITY_NEW_TASK or
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK

                            startActivity(intent)
                            finish()

                        } else {

                            val errorMessage =
                                response.errorBody()?.string()
                                    ?: response.body()?.message
                                    ?: "Invalid email or password"

                            Log.e(
                                "LOGIN_DEBUG",
                                "Login failed: $errorMessage"
                            )

                            Toast.makeText(
                                this@LoginActivity,
                                errorMessage,
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        binding.btnLogin.isEnabled = true

                        Log.e(
                            "LOGIN_DEBUG",
                            "Network failure",
                            t
                        )

                        Toast.makeText(
                            this@LoginActivity,
                            "Network error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }

        // Navigate to Register screen
        binding.tvRegister.setOnClickListener {

            val intent = Intent(
                this@LoginActivity,
                RegisterActivity::class.java
            )

            startActivity(intent)
        }
    }
}
