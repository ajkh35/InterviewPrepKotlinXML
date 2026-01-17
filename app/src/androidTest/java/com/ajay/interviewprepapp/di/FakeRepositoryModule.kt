package com.ajay.interviewprepapp.di

import com.ajay.interviewprepapp.data.FakeUserRepository
import com.ajay.interviewprepapp.users_list_screen.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DataModule::class]
)
object FakeRepositoryModule {

    @Provides
    @Singleton
    fun provideFakeUserRepository(): FakeUserRepository =
        FakeUserRepository()

    @Provides
    fun provideUserRepository(
        fake: FakeUserRepository
    ): UserRepository = fake
}
