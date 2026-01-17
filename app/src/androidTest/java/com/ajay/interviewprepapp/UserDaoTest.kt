package com.ajay.interviewprepapp

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ajay.interviewprepapp.data.local.AppDatabase
import com.ajay.interviewprepapp.data.local.UserDao
import com.ajay.interviewprepapp.data.local.UserEntity
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: UserDao

    private val fakeEntities = listOf(UserEntity(1, "Ajay", "Singh", "Male", 32, ""))

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()

        dao = db.userDao()
    }

    @Test
    fun insert_and_read_users() = runTest {
        dao.insertUsers(fakeEntities)

        val users = dao.getUsers()

        assertEquals(1, users.size)
    }
}