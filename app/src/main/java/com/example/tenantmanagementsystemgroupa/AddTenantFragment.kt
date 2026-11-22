package com.example.tenantmanagementsystemgroupa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.tenantmanagementsystemgroupa.databinding.FragmentAddTenantBinding

class AddTenantFragment : Fragment() {

    private var _binding: FragmentAddTenantBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddTenantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.saveButton.setOnClickListener {

            val name = binding.tenantNameEditText.text.toString().trim()
            val phone = binding.phoneEditText.text.toString().trim()
            val rent = binding.rentEditText.text.toString().trim()

            // Validate empty fields
            if (name.isBlank() || phone.isBlank() || rent.isBlank()) {
                Toast.makeText(
                    requireContext(),
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Validate rent
            val rentAmount = rent.toDoubleOrNull()

            if (rentAmount == null || rentAmount <= 0) {
                Toast.makeText(
                    requireContext(),
                    "Please enter a valid rent amount",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Create tenant
            val tenant = Tenant(name, phone, rent)

            // Save tenant
            TenantRepository.addTenant(requireContext(), tenant)

            Toast.makeText(
                requireContext(),
                "Tenant saved successfully!",
                Toast.LENGTH_SHORT
            ).show()

            // Navigate directly to View Tenants
            findNavController().navigate(R.id.action_add_to_view)
        }
    }

    override fun onDestroyView() {
        super.onDestroy()
        _binding = null
    }
}