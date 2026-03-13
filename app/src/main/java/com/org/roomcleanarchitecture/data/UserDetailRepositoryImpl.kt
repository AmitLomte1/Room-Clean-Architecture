package com.org.roomcleanarchitecture.data

import com.org.roomcleanarchitecture.data.dao.UserDetailDao
import com.org.roomcleanarchitecture.domain.model.UserDataModel
import com.org.roomcleanarchitecture.domain.repository.UserDetailRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserDetailRepositoryImpl @Inject constructor(private val dao: UserDetailDao):
    UserDetailRepository {
    override suspend fun addUser(userDataModel: UserDataModel) {
        dao.insertUserDetail(userDataModel)
    }

    override suspend fun getAllUsers(): Flow<List<UserDataModel>> {
        return dao.getAllUserDetail()
    }

    override suspend fun updateUserDetails(userDataModel: UserDataModel) {
        dao.updateUserDetails(userDataModel)
    }

    override suspend fun deleteUser(userDataModel: UserDataModel) {
        dao.deleteUserDetail(userDataModel)
    }

    override suspend fun getUserById(id: Int) {
        dao.getUserDetailById(id)
    }

}