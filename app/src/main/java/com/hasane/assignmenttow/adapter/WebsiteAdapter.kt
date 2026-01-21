package com.hasane.assignmenttow.adapter

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.hasane.assignmenttow.databinding.ViewDesignBinding
import com.hasane.assignmenttow.model.Website
import java.net.URL

class WebsiteAdapter(val activity: Activity, var data: ArrayList<Website>) : BaseAdapter() {
    override fun getCount(): Int {
        return data.size
    }

    override fun getItem(position: Int): Any? {
        return data[position]
    }

    override fun getItemId(position: Int): Long {
        return data[position].id.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {
        val root: View
        val binding: ViewDesignBinding
        if (convertView == null) {
            binding = ViewDesignBinding.inflate(activity.layoutInflater)
            root = binding.root
            root.tag = binding
        } else {
            root = convertView
            binding = root.tag as ViewDesignBinding
        }
        val website = data[position]

        binding.name.text = website.name
        binding.founder.text = website.founder
        binding.year.text = website.launchYear.toString()
        binding.ratingBar.rating = website.rate.toFloat()
        binding.icon.setImageResource(
            activity.resources.getIdentifier(
                website.icon,
                "drawable",
                activity.packageName
            )
        )

        binding.link.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(website.url))
            activity.startActivity(intent)
        }
        return root
    }
}