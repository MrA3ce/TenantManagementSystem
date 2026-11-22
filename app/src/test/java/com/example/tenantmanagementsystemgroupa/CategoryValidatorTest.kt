
package com.example.tenantmanagementsystemgroupa

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CategoryValidatorTest {

    @Test
    fun validCategoryIsAccepted() {
        val result = CategoryValidator.validateCategory(
            "Garbage Collection",
            listOf("Rent", "Water")
        )

        assertNull(result)
    }

    @Test
    fun blankCategoryIsRejected() {
        val result = CategoryValidator.validateCategory(
            "",
            listOf("Rent", "Water")
        )

        assertEquals("Enter a category name", result)
    }

    @Test
    fun duplicateCategoryIsRejected() {
        val result = CategoryValidator.validateCategory(
            "Rent",
            listOf("Rent", "Water")
        )

        assertEquals("Category already exists", result)
    }

    @Test
    fun duplicateCategoryIsCaseInsensitive() {
        val result = CategoryValidator.validateCategory(
            "rent",
            listOf("Rent", "Water")
        )

        assertEquals("Category already exists", result)
    }

    @Test
    fun whitespaceCategoryIsRejected() {
        val result = CategoryValidator.validateCategory(
            "   ",
            listOf("Rent", "Water")
        )

        assertEquals("Enter a category name", result)
    }
}
