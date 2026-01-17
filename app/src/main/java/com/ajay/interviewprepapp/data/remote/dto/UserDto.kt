package com.ajay.interviewprepapp.data.remote.dto

import com.ajay.interviewprepapp.data.local.UserEntity
import com.ajay.interviewprepapp.model.User

data class UserDto(val id: Int, val firstName: String, val lastName: String, val gender: String, val image: String, val age: Int) {

    fun toUser(): User {
        return User(id, firstName, lastName, gender, image, age)
    }

    fun toUserEntity(): UserEntity {
        return UserEntity(id, firstName, lastName, gender, age, image)
    }
}
