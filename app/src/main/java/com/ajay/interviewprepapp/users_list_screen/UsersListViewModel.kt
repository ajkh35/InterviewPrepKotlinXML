package com.ajay.interviewprepapp.users_list_screen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsersListViewModel @Inject constructor(private val userRepository: UserRepository) : ViewModel() {

    private val _uiState = MutableLiveData<UIState>()
    val uiState: LiveData<UIState> = _uiState

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UIState.Loading

            userRepository.getUsers()
                .onSuccess {
                    _uiState.value = UIState.Success(it)
                }.onFailure {
                    _uiState.value = UIState.Error(it.message ?: "Unknown error")
                }
        }
    }
}