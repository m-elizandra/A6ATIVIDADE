package com.example.a6nova.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.a6nova.data.AppDatabase
import com.example.a6nova.data.User
import com.example.a6nova.databinding.FragmentFormUserBinding
import kotlinx.coroutines.launch

class UserFormFragment : Fragment() {

    private var _binding: FragmentFormUserBinding? = null
    private val binding: FragmentFormUserBinding
        get() = _binding!!

    private val userDao by lazy {
        AppDatabase.instance(requireContext()).userDao()
    }

    companion object {
        fun newInstance() = UserFormFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            saveUser()
        }
    }

    private fun saveUser() {
        val name = binding.etName.text?.toString()?.trim().orEmpty()
        val email = binding.etEmail.text?.toString()?.trim().orEmpty()

        if (name.isBlank() || email.isBlank()) {
            Toast.makeText(requireContext(), "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        viewLifecycleOwner.lifecycleScope.launch {
            userDao.addUser(
                User(
                    fullName = name,
                    emailAddress = email
                )
            )
            Toast.makeText(requireContext(), "Usuário salvo", Toast.LENGTH_SHORT).show()
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
