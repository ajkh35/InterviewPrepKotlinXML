package com.ajay.interviewprepapp.di

import android.content.Context
import androidx.room.Room
import com.ajay.interviewprepapp.data.UserRepositoryImpl
import com.ajay.interviewprepapp.data.local.AppDatabase
import com.ajay.interviewprepapp.data.local.UserDao
import com.ajay.interviewprepapp.data.remote.ApiInterface
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    fun provideApiInterface(retrofit: Retrofit): ApiInterface =
        retrofit.create(ApiInterface::class.java)

    @Provides
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_db"
        ).build()

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    fun provideUserRepository(
        api: ApiInterface,
        userDao: UserDao
    ): UserRepository {
        return UserRepositoryImpl(api, userDao)
    }
}