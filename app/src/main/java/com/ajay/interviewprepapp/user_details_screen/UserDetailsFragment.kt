package com.ajay.interviewprepapp.user_details_screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.ajay.interviewprepapp.R
import com.ajay.interviewprepapp.databinding.FragmentUserDetailsBinding
import com.ajay.interviewprepapp.databinding.FragmentUsersListBinding
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import java.lang.StringBuilder

@AndroidEntryPoint
class UserDetailsFragment : Fragment() {

    private var _binding: FragmentUserDetailsBinding? = null
    private val binding get() = _binding!!

    private val args: UserDetailsFragmentArgs by navArgs()

    private val viewModel: UserDetailsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUserDetailsBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userId = args.userId

        viewModel.loadUser(userId)

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when(state) {
                is UserDetailsUIState.Loading -> {
                    binding.progress.visibility = View.VISIBLE
                    binding.textError.visibility = View.GONE
                    binding.llData.visibility = View.GONE
                }

                is UserDetailsUIState.Success -> {
                    binding.progress.visibility = View.GONE
                    binding.textError.visibility = View.GONE
                    binding.llData.visibility = View.VISIBLE

                    Glide.with(requireContext())
                        .load(state.user.image)
                        .into(binding.imgAvatar)

                    val stringBuilder = StringBuilder()
                    stringBuilder.append(getString(R.string.name))
                    stringBuilder.append(" ").append(state.user.firstName).append(" ").append(state.user.lastName)
                    binding.txtName.text = stringBuilder.toString()

                    stringBuilder.clear()
                    stringBuilder.append(getString(R.string.age))
                    stringBuilder.append(" ").append(state.user.age)
                    binding.txtAge.text = stringBuilder.toString()
                }

                is UserDetailsUIState.Error -> {
                    binding.progress.visibility = View.GONE
                    binding.textError.visibility = View.VISIBLE
                    binding.llData.visibility = View.GONE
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
        fun newInstance() = UserDetailsFragment()
    }
}