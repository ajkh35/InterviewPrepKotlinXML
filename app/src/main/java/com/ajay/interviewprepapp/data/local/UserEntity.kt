package com.ajay.interviewprepapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ajay.interviewprepapp.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val firstName: String,
    val lastName: String,
    val gender: String,
    val age: Int,
    val image: String,
)
