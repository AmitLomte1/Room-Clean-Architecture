package com.org.roomcleanarchitecture.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.org.roomcleanarchitecture.domain.model.UserDataModel
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDetailDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserDetail(userDetail: UserDataModel)

    @Query("SELECT * FROM 'user_detail' WHERE id = :id")
    suspend fun getUserDetailById(id: Int): UserDataModel

    @Update
    suspend fun updateUserDetails(userDetail: UserDataModel)

    @Delete
    suspend fun deleteUserDetail(userDetail: UserDataModel)

    @Query("DELETE FROM 'user_detail' WHERE id = :id")
    suspend fun deleteUserDetailById(id: Int)

    @Query("Select * from 'user_detail'")
    suspend fun getAllUserDetail(): Flow<List<UserDataModel>>

    @Query("Select * from 'user_detail' where name = :name")
    suspend fun getUserDetailByName(name: String): Flow<List<UserDataModel>>

    @Query("Update 'user_detail' set number = :number")
    suspend fun updateNumberByName(number: String)
}