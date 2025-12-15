package com.chema.ejemplobbdd.db.repo

import com.chema.ejemplobbdd.db.dao.UserDao
import com.chema.ejemplobbdd.db.entity.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {

    // Por defecto usamos getAllUsers que ya ordenaba por nombre, 
    // pero ahora tenemos métodos explícitos.
    val allUsers: Flow<List<User>> = userDao.getAllUsers()

    suspend fun insert(user: User) {
        userDao.insert(user)
    }

    suspend fun update(user: User) {
        userDao.update(user)
    }

    suspend fun delete(user: User) {
        userDao.delete(user)
    }

    fun getUserById(uid: Int): Flow<User> {
        return userDao.getUserById(uid)
    }
    
    fun getAdultUsers(): Flow<List<User>> {
        return userDao.getAdultUsers()
    }

    // Nuevos métodos de ordenación
    fun getUsersOrderedByName(): Flow<List<User>> {
        return userDao.getUsersOrderedByName()
    }

    fun getUsersOrderedByIdDesc(): Flow<List<User>> {
        return userDao.getUsersOrderedByIdDesc()
    }
}