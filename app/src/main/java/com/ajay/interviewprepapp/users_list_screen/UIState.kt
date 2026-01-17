package com.ajay.interviewprepapp.users_list_screen

import com.ajay.interviewprepapp.model.User

sealed class UIState {
    object Loading : UIState()

    data class Success(val data: List<User>) : UIState()
    data class Error(val message: String) : UIState()
}