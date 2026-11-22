
package com.example.tenantmanagementsystemgroupa

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.tenantmanagementsystemgroupa.databinding.FragmentSettingsBinding
import org.json.JSONArray

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private lateinit var preferences: android.content.SharedPreferences

    private val categories = mutableListOf<String>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        preferences = requireContext().getSharedPreferences(
            "TenantManagementSettings",
            Context.MODE_PRIVATE
        )

        loadCategories()

        // Bill reminder options
        val reminderOptions = listOf(
            "1 day",
            "2 days",
            "3 days",
            "5 days",
            "7 days"
        )

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            reminderOptions
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.reminderDaysSpinner.adapter = adapter

        // Restore previously saved reminder
        val savedReminderIndex = preferences.getInt("reminderDays", 0)
        binding.reminderDaysSpinner.setSelection(savedReminderIndex)

        displayCategories()

        // Add bill category
        binding.addCategoryButton.setOnClickListener {

            val newCategory = binding.newCategoryEditText.text
                .toString()
                .trim()

            // Use CategoryValidator
            val errorMessage = CategoryValidator.validateCategory(
                newCategory,
                categories
            )

            if (errorMessage != null) {

                Toast.makeText(
                    requireContext(),
                    errorMessage,
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                categories.add(newCategory)

                saveCategories()
                displayCategories()

                binding.newCategoryEditText.text.clear()

                Toast.makeText(
                    requireContext(),
                    "Category added successfully",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Save reminder settings
        binding.saveSettingsButton.setOnClickListener {

            val selectedIndex =
                binding.reminderDaysSpinner.selectedItemPosition

            preferences.edit()
                .putInt("reminderDays", selectedIndex)
                .apply()

            Toast.makeText(
                requireContext(),
                "Settings saved successfully!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Load saved categories
    private fun loadCategories() {

        val savedCategories = preferences.getString("categories", null)

        if (savedCategories == null) {

            categories.addAll(
                listOf(
                    "Rent",
                    "Utilities",
                    "Internet",
                    "Water",
                    "Electricity"
                )
            )

        } else {

            try {
                val jsonArray = JSONArray(savedCategories)

                for (i in 0 until jsonArray.length()) {
                    categories.add(jsonArray.getString(i))
                }

            } catch (e: Exception) {
                e.printStackTrace()

                categories.addAll(
                    listOf(
                        "Rent",
                        "Utilities",
                        "Internet",
                        "Water",
                        "Electricity"
                    )
                )
            }
        }
    }

    // Save categories locally
    private fun saveCategories() {

        val jsonArray = JSONArray()

        categories.forEach { category ->
            jsonArray.put(category)
        }

        preferences.edit()
            .putString("categories", jsonArray.toString())
            .apply()
    }

    // Display each category on a separate line
    private fun displayCategories() {

        binding.categoriesTextView.text =
            categories.joinToString(separator = "\n") { "• $it" }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
