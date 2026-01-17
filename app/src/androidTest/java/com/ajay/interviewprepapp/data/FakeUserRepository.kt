package com.ajay.interviewprepapp.data

import com.ajay.interviewprepapp.model.User
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import javax.inject.Inject

class FakeUserRepository @Inject constructor() : UserRepository {

    var shouldFail = false
    var users = fakeUsers

    companion object {
        val fakeUsers = listOf(User(1, "John", "Doe", "Male", "", 30))
    }

    override suspend fun getUsers(): Result<List<User>> {
        return if (shouldFail) {
            Result.failure(Exception("Error"))
        } else {
            Result.success(users)
        }
    }
}