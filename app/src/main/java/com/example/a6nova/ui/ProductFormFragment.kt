package com.example.a6nova.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.a6nova.data.AppDatabase
import com.example.a6nova.data.Product
import com.example.a6nova.databinding.FragmentFormProductBinding
import kotlinx.coroutines.launch

class ProductFormFragment : Fragment() {

    private var _binding: FragmentFormProductBinding? = null
    private val binding: FragmentFormProductBinding
        get() = _binding!!

    private val productDao by lazy {
        AppDatabase.instance(requireContext()).productDao()
    }

    companion object {
        fun newInstance() = ProductFormFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = binding.etName.text?.toString()?.trim().orEmpty()
        val priceText = binding.etPrice.text?.toString()?.replace(",", ".")?.trim().orEmpty()

        if (name.isBlank() || priceText.isBlank()) {
            Toast.makeText(requireContext(), "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceText.toDoubleOrNull()
        if (price == null) {
            Toast.makeText(requireContext(), "Preço inválido", Toast.LENGTH_SHORT).show()
            return
        }

        viewLifecycleOwner.lifecycleScope.launch {
            productDao.addProduct(
                Product(
                    description = name,
                    unitPrice = price
                )
            )
            Toast.makeText(requireContext(), "Produto salvo", Toast.LENGTH_SHORT).show()
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
