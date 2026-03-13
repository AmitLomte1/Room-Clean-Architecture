package com.org.roomcleanarchitecture.domain.repository

import com.org.roomcleanarchitecture.domain.model.UserDataModel
import kotlinx.coroutines.flow.Flow

interface UserDetailRepository {
    suspend fun addUser(userDataModel: UserDataModel)
    suspend fun getAllUsers(): Flow<List<UserDataModel>>
    suspend fun updateUserDetails(userDataModel: UserDataModel)
    suspend fun deleteUser(userDataModel: UserDataModel)
    suspend fun getUserById(id: Int)
}