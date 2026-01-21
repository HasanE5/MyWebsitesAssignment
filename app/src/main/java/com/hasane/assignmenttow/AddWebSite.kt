package com.hasane.assignmenttow

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hasane.assignmenttow.databinding.ActivityAddWebSiteBinding
import com.hasane.assignmenttow.model.Website
import com.hasane.assignmenttow.model.WebsiteManager

class AddWebSite : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityAddWebSiteBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val currentEmail = intent.getStringExtra("currentEmail")

        val websiteData = WebsiteManager.getWebsites(this, currentEmail!!)

        binding.btnAdd.setOnClickListener {
            val currentEmail = intent.getStringExtra("currentEmail") ?: return@setOnClickListener
            val websites = WebsiteManager.getWebsites(this, currentEmail)
            val website = Website(
                id = websites.size + 1,
                name = binding.name.text.toString(),
                url = binding.link.text.toString(),
                founder = binding.founder.text.toString(),
                launchYear = binding.year.text.toString().toIntOrNull() ?: 0,
                icon = binding.icon.text.toString(),
                rate = binding.ratingBar.rating.toDouble()
            )
            WebsiteManager.addWebsite(this, currentEmail, website)
            Toast.makeText(this, "Added Successfully", Toast.LENGTH_SHORT).show()
        }

        binding.btnView.setOnClickListener {
            val currentEmail = intent.getStringExtra("currentEmail") ?: return@setOnClickListener
            val intent = Intent(this, ViewWebsitesActivity::class.java)
            intent.putExtra("currentEmail", currentEmail)
            startActivity(intent)
        }
    }
}