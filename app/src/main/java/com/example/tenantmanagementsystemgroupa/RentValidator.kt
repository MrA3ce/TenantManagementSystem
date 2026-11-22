package com.example.tenantmanagementsystemgroupa

object RentValidator {

    fun isValidRent(amount: String): Boolean {
        val rent = amount.toDoubleOrNull()
        return rent != null && rent > 0
    }
}