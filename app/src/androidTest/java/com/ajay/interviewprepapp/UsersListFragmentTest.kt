package com.ajay.interviewprepapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.ajay.interviewprepapp.data.FakeUserRepository
import com.ajay.interviewprepapp.users_list_screen.UsersListFragment
import com.ajay.interviewprepapp.users_list_screen.UsersListViewModel
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class UsersListFragmentTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var repository: FakeUserRepository

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun users_are_displayed_on_success() = runTest {
        launchFragmentInHiltContainer<UsersListFragment>()

        onView(withId(R.id.recycler_users_list)).check(matches(isDisplayed()))
        onView(withId(R.id.recycler_users_list)).check(matches(hasMinimumChildCount(1)))
    }

    @Test
    fun error_displayed_on_failure() = runTest {
        repository.shouldFail = true
        launchFragmentInHiltContainer<UsersListFragment>()

        onView(withId(R.id.text_error)).check(matches(isDisplayed()))
    }
}