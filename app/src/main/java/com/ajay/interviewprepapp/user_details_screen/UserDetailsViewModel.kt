package com.ajay.interviewprepapp.user_details_screen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ajay.interviewprepapp.users_list_screen.UIState
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserDetailsViewModel @Inject constructor(private val userRepository: UserRepository) : ViewModel() {

    private val _uiState = MutableLiveData<UserDetailsUIState>()
    val uiState: LiveData<UserDetailsUIState> = _uiState

    fun loadUser(userId: Int) {
        viewModelScope.launch {
            _uiState.value = UserDetailsUIState.Loading

            userRepository.getUserById(userId)
                .onSuccess {
                    _uiState.value = UserDetailsUIState.Success(it)
                }.onFailure {
                    _uiState.value = UserDetailsUIState.Error(it.message ?: "Unknown error")
                }
        }
    }
}