package com.example.tenantmanagementsystemgroupa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.tenantmanagementsystemgroupa.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateDashboard()

        // Open Add Tenant
        binding.addTenantButton.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_add)
        }

        // Open View Tenants
        binding.viewTenantsButton.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_view)
        }

        // Open Settings
        binding.settingsButton.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_settings)
        }
    }

    private fun updateDashboard() {
        binding.tenantCountTextView.text =
            "Tenants\n${TenantRepository.tenantCount()}"

        binding.totalRentTextView.text =
            "Total rent\nKSh ${"%,.2f".format(TenantRepository.totalRent())}"
    }

    override fun onDestroyView() {
        super.onDestroy()
        _binding = null
    }
}