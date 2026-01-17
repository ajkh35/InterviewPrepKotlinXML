package com.ajay.interviewprepapp.user_details_screen

import com.ajay.interviewprepapp.model.User

sealed class UserDetailsUIState {

    object Loading : UserDetailsUIState()

    data class Success(val user: User) : UserDetailsUIState()

    data class Error(val message: String) : UserDetailsUIState()
}