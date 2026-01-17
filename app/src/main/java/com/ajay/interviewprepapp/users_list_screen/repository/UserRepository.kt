package com.ajay.interviewprepapp.users_list_screen.repository

import com.ajay.interviewprepapp.model.User

interface UserRepository {

    suspend fun getUsers(): Result<List<User>>

    suspend fun getUserById(userId: Int): Result<User>
}