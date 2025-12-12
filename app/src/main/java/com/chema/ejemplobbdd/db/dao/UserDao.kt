package com.chema.ejemplobbdd.db.dao

import androidx.room.*
import com.chema.ejemplobbdd.db.entity.User

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    @Query("SELECT * FROM user ORDER BY first_name ASC")
    fun getAllUsers(): List<User>

    @Query("SELECT * FROM user WHERE uid = :uid")
    fun getUserById(uid: Int): User?
}