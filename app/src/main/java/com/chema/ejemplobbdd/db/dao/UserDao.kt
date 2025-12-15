package com.chema.ejemplobbdd.db.dao

import androidx.room.*
import com.chema.ejemplobbdd.db.entity.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    @Query("SELECT * FROM user ORDER BY first_name ASC")
    fun getAllUsers(): Flow<List<User>>

    @Query("SELECT * FROM user WHERE uid = :uid")
    fun getUserById(uid: Int): Flow<User>
    
    @Query("SELECT * FROM user WHERE age >= 18")
    fun getAdultUsers(): Flow<List<User>>

    // Nuevas consultas de ordenación
    @Query("SELECT * FROM user ORDER BY first_name ASC")
    fun getUsersOrderedByName(): Flow<List<User>>

    @Query("SELECT * FROM user ORDER BY uid DESC")
    fun getUsersOrderedByIdDesc(): Flow<List<User>>
}