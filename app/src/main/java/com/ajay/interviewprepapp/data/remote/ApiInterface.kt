package com.ajay.interviewprepapp.data.remote

import com.ajay.interviewprepapp.data.remote.dto.UserDto
import com.ajay.interviewprepapp.data.remote.dto.UserResponseDto
import com.ajay.interviewprepapp.model.User
import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {

    @GET("users")
    suspend fun getUsers(): UserResponseDto

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") userId: Int): UserDto
}