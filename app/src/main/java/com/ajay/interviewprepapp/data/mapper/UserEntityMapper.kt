package com.ajay.interviewprepapp.data.mapper

import com.ajay.interviewprepapp.data.local.UserEntity
import com.ajay.interviewprepapp.model.User

fun UserEntity.toUser() = User(id, firstName, lastName, gender, image, age)

fun User.toUserEntity() = UserEntity(id, firstName, lastName, gender, age, image)