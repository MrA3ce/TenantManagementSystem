
package com.example.tenantmanagementsystemgroupa

object CategoryValidator {

    fun validateCategory(
        newCategory: String,
        existingCategories: List<String>
    ): String? {

        val category = newCategory.trim()

        return when {
            category.isEmpty() -> "Enter a category name"

            existingCategories.any {
                it.equals(category, ignoreCase = true)
            } -> "Category already exists"

            else -> null
        }
    }
}
