package com.ajay.interviewprepapp

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.ajay.interviewprepapp.data.FakeUserRepository
import com.ajay.interviewprepapp.model.User
import com.ajay.interviewprepapp.rules.MainDispatcherRule
import com.ajay.interviewprepapp.users_list_screen.UIState
import com.ajay.interviewprepapp.users_list_screen.UsersListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UsersViewModelUnitTest {

    private lateinit var repository: FakeUserRepository
    private lateinit var usersViewModel: UsersListViewModel

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val fakeUsers = FakeUserRepository.fakeUsers

    @Before
    fun setup() {
        repository = FakeUserRepository()
        usersViewModel = UsersListViewModel(repository)
    }

    @Test
    fun `emits success state when repository succeeds`() = runTest {
        repository.users = fakeUsers

        usersViewModel.loadUsers()
        advanceUntilIdle()

        assert(usersViewModel.uiState.value is UIState.Success)
        assertEquals( fakeUsers,(usersViewModel.uiState.value as UIState.Success).data)
    }

    @Test
    fun `emits error state when repository fails`() = runTest {
        repository.shouldFail = true

        usersViewModel.loadUsers()
        advanceUntilIdle()

        assert(usersViewModel.uiState.value is UIState.Error)
    }
}