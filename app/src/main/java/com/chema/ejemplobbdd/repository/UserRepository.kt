package com.chema.ejemplobbdd.repository

/*
ESTE ARCHIVO ESTÁ OBSOLETO.
Se ha movido a: com.chema.ejemplobbdd.db.repo.UserRepository
para cumplir con la estructura de la guía.

Puedes eliminar este archivo de forma segura.

import com.chema.ejemplobbdd.db.dao.UserDao
import com.chema.ejemplobbdd.db.entity.User

class UserRepository(private val userDao: UserDao) {

    suspend fun getAllUsers(): List<User> {
        return userDao.getAllUsers()
    }
    
    suspend fun getUserById(uid: Int): User? {
        return userDao.getUserById(uid)
    }

    suspend fun insert(user: User) {
        userDao.insert(user)
    }
    
    suspend fun delete(user: User) {
        userDao.delete(user)
    }
    
    suspend fun update(user: User) {
        userDao.update(user)
    }
}
*/