package com.ajay.interviewprepapp.users_list_screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ajay.interviewprepapp.R
import com.ajay.interviewprepapp.databinding.FragmentUsersListBinding
import com.ajay.interviewprepapp.model.User
import com.ajay.interviewprepapp.users_list_screen.adapters.UsersListAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UsersListFragment : Fragment() {

    private var _binding: FragmentUsersListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: UsersListAdapter

    private val viewModel: UsersListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUsersListBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = UsersListAdapter { user ->
            val action = UsersListFragmentDirections.actionUsersListFragmentToUserDetailsFragment(user.id)
            findNavController().navigate(action)
        }

        binding.recyclerUsersList.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerUsersList.adapter = adapter

        viewModel.loadUsers()
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when(state) {
                is UIState.Loading -> {
                    binding.progress.visibility = View.VISIBLE
                    binding.textError.visibility = View.GONE
                    binding.recyclerUsersList.visibility = View.GONE
                }
                is UIState.Success -> {
                    binding.progress.visibility = View.GONE
                    binding.textError.visibility = View.GONE
                    binding.recyclerUsersList.visibility = View.VISIBLE
                    adapter.submitList(state.data)
                }
                is UIState.Error -> {
                    binding.progress.visibility = View.GONE
                    binding.textError.visibility = View.VISIBLE
                    binding.recyclerUsersList.visibility = View.GONE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance() = UsersListFragment()
    }
}