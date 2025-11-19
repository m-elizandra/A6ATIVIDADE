package com.example.a6nova.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {

    @Query("SELECT * FROM user_table ORDER BY fullName")
    suspend fun loadUsers(): List<User>

    @Insert
    suspend fun addUser(user: User)
}
