package com.hasane.assignmenttow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hasane.assignmenttow.adapter.WebsiteAdapter
import com.hasane.assignmenttow.databinding.ActivityAddWebSiteBinding
import com.hasane.assignmenttow.databinding.ActivityViewWebsitesBinding
import com.hasane.assignmenttow.model.WebsiteManager

class ViewWebsitesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityViewWebsitesBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val currentEmail = intent.getStringExtra("currentEmail") ?: return
        val myWebsites = WebsiteManager.getWebsites(this, currentEmail)
        val adapter = WebsiteAdapter(this, ArrayList(myWebsites))
        binding.lvWebsites.adapter = adapter

    }
}