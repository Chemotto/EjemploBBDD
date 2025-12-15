package com.chema.ejemplobbdd.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User(
    @PrimaryKey(autoGenerate = true)
    var uid: Int = 0,

    @ColumnInfo(name = "first_name")
    var firstName: String? = null,

    @ColumnInfo(name = "last_name")
    var lastName: String? = null,

    @ColumnInfo(defaultValue = "0")
    var age: Int = 0,

    @ColumnInfo(name = "email", defaultValue = "NULL")
    var email: String? = null,

    @ColumnInfo(name = "created_at")
    var date: Long = System.currentTimeMillis()
) {
    @Ignore
    val fullName: String = "$firstName $lastName"
}