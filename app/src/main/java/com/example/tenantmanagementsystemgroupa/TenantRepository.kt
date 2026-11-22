package com.example.tenantmanagementsystemgroupa

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object TenantRepository {

    private val tenants = mutableListOf<Tenant>()

    private const val PREFS_NAME = "TenantManagementPrefs"
    private const val TENANTS_KEY = "tenants"

    // Return all tenants
    fun getTenants(): List<Tenant> {
        return tenants
    }

    // Load tenants from permanent storage
    fun loadTenants(context: Context) {
        tenants.clear()

        val preferences = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        val savedData = preferences.getString(TENANTS_KEY, null)

        if (savedData != null) {
            try {
                val jsonArray = JSONArray(savedData)

                for (i in 0 until jsonArray.length()) {
                    val jsonObject = jsonArray.getJSONObject(i)

                    val tenant = Tenant(
                        name = jsonObject.getString("name"),
                        phone = jsonObject.getString("phone"),
                        rent = jsonObject.getString("rent")
                    )

                    tenants.add(tenant)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // Add tenant and save permanently
    fun addTenant(context: Context, tenant: Tenant) {
        tenants.add(tenant)
        saveTenants(context)
    }

    // Save tenant list
    private fun saveTenants(context: Context) {

        val jsonArray = JSONArray()

        for (tenant in tenants) {
            val jsonObject = JSONObject()

            jsonObject.put("name", tenant.name)
            jsonObject.put("phone", tenant.phone)
            jsonObject.put("rent", tenant.rent)

            jsonArray.put(jsonObject)
        }

        val preferences = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        preferences.edit()
            .putString(TENANTS_KEY, jsonArray.toString())
            .apply()
    }

    // Calculate total rent
    fun totalRent(): Double {
        return tenants.sumOf {
            it.rent.toDoubleOrNull() ?: 0.0
        }
    }

    // Get number of tenants
    fun tenantCount(): Int {
        return tenants.size
    }
}