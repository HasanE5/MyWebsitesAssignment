package com.hasane.assignmenttow.model

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object WebsiteManager {
    fun addWebsite(context: Context, email: String, website: Website) {
        val websites = getWebsites(context, email).toMutableList()
        websites.add(website)
        saveWebsites(context, email, websites)
    }

    fun getWebsites(context: Context, email: String): List<Website> {
        val prefs = context.getSharedPreferences("WebsitesData", Context.MODE_PRIVATE)
        val json = prefs.getString("${email}_websites", null) ?: return emptyList()
        val type = object : TypeToken<List<Website>>() {}.type
        return Gson().fromJson(json, type)
    }

    fun saveWebsites(context: Context, email: String, websites: List<Website>) {
        val prefs = context.getSharedPreferences("WebsitesData", Context.MODE_PRIVATE)
        val editor = prefs.edit()
        val json = Gson().toJson(websites)
        editor.putString("${email}_websites", json)
        editor.apply()
    }

}