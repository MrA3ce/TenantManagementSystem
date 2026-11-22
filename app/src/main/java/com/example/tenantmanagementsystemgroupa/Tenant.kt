
package com.example.tenantmanagementsystemgroupa

import java.io.Serializable

// Stores information about one tenant.
data class Tenant(
    val name: String,
    val phone: String,
    val rent: String
) : Serializable {

    // Displays the tenant's information.
    fun summary(): String {
        return "Tenant: $name\nPhone: $phone\nRent: KSh $rent"
    }
}
