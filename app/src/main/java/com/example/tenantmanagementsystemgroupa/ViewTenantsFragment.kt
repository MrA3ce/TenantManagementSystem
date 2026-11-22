package com.example.tenantmanagementsystemgroupa

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.tenantmanagementsystemgroupa.databinding.FragmentViewTenantsBinding

class ViewTenantsFragment : Fragment() {

    private var _binding: FragmentViewTenantsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentViewTenantsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        displayTenants()

        binding.callButton.setOnClickListener {
            val tenants = TenantRepository.getTenants()
            val tenant = tenants.lastOrNull()

            if (tenant != null) {
                val dialIntent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:${tenant.phone}")
                )
                startActivity(dialIntent)
            } else {
                Toast.makeText(
                    requireContext(),
                    "No tenant available to call",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun displayTenants() {
        val tenants = TenantRepository.getTenants()

        binding.allTenantsTextView.text =
            if (tenants.isEmpty()) {
                "No tenants have been added yet."
            } else {
                tenants.joinToString("\n\n") { tenant ->
                    tenant.summary()
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroy()
        _binding = null
    }
}