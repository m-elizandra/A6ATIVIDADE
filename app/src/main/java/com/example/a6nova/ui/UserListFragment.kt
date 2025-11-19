package com.example.a6nova.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a6nova.R
import com.example.a6nova.data.AppDatabase
import com.example.a6nova.databinding.FragmentListBinding
import kotlinx.coroutines.launch

class UserListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding: FragmentListBinding
        get() = _binding!!

    private val userDao by lazy {
        AppDatabase.instance(requireContext()).userDao()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
        }

        binding.btnAdd.setOnClickListener {
            parentFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container, UserFormFragment.newInstance())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onResume() {
        super.onResume()
        reloadUsers()
    }

    private fun reloadUsers() {
        viewLifecycleOwner.lifecycleScope.launch {
            val users = userDao.loadUsers()
            val names = users.map { it.fullName }
            binding.recyclerView.adapter = SimpleTextAdapter(names)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
