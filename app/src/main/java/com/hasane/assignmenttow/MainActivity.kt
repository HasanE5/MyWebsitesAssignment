package com.hasane.assignmenttow

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hasane.assignmenttow.databinding.ActivityMainBinding
import com.hasane.assignmenttow.model.Users

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val user: MutableList<Users> = mutableListOf()
        user.add(Users("1", "12345678"))
        user.add(Users("2", "12345678"))
        user.add(Users("3", "12345678"))
        user.add(Users("4", "12345678"))
        user.add(Users("5", "12345678"))

        binding.login.setOnClickListener {
            val email = binding.email.text.toString()
            val password = binding.password.text.toString()
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both inputs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 8) {
                Toast.makeText(
                    this,
                    "Password must be at least 8 characters long",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            var found = false
            for (i in user.indices) {

                if (!binding.agreed.isChecked) {
                    Toast.makeText(
                        this,
                        "Please agree to the terms and conditions",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
                if (email == user[i].email && password == user[i].password) {

                    val intent = Intent(this, AddWebSite::class.java)
                    intent.putExtra("currentEmail", email)
                    startActivity(intent)

                    found = true
                    break
                }
            }
            if (!found) {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

