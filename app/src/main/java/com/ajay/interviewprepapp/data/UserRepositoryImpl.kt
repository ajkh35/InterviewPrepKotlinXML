package com.ajay.interviewprepapp.data

import com.ajay.interviewprepapp.data.local.UserDao
import com.ajay.interviewprepapp.data.mapper.toUser
import com.ajay.interviewprepapp.data.remote.ApiInterface
import com.ajay.interviewprepapp.model.User
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val apiInterface: ApiInterface, private val userDao: UserDao) : UserRepository {

    override suspend fun getUsers() : Result<List<User>> {
        return try {
            val response = apiInterface.getUsers()
            val userEntities = response.users.map { it.toUserEntity() }

            userDao.clearUsers()
            userDao.insertUsers(userEntities)

            Result.success(userEntities.map { it.toUser() })
        } catch (e: Exception) {
            val cachedUsers = userDao.getUsers()
            if (cachedUsers.isNotEmpty()) {
                Result.success(cachedUsers.map { it.toUser() })
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun getUserById(userId: Int): Result<User> {
        return try {
            val userDto = apiInterface.getUserById(userId)
            val user = userDto.toUser()

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}