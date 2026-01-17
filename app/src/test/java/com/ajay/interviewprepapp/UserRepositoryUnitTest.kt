package com.ajay.interviewprepapp

import com.ajay.interviewprepapp.data.FakeUserRepository
import com.ajay.interviewprepapp.model.User
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class UserRepositoryUnitTest {

    private lateinit var repository: FakeUserRepository
    private val fakeUsers = FakeUserRepository.fakeUsers

    @Before
    fun setup() {
        repository = FakeUserRepository()
    }

    @Test
    fun `return users when repository succeeds`() = runTest {
        repository.users = fakeUsers

        val result = repository.getUsers()

        assertTrue(result.isSuccess)
        assertEquals(result.getOrNull(), fakeUsers)
    }

    @Test
    fun `returns error when repository fails`() = runTest {
        repository.shouldFail = true

        val result = repository.getUsers()

        assertTrue(result.isFailure)
    }
}