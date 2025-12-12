package com.chema.ejemplobbdd

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.chema.ejemplobbdd.db.AppDatabase
import com.chema.ejemplobbdd.db.entity.User
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Obtenemos una instancia de la base de datos
        val db = AppDatabase.getDatabase(this)

        // 2. Usamos un lifecycleScope para lanzar una corrutina
        lifecycleScope.launch {
            // 3. Creamos un nuevo usuario
            val newUser = User(firstName = "Ada", lastName = "Lovelace", age = 36, email = "ada@lovelace.com")
            
            // 4. Usamos el DAO para insertarlo en un hilo de fondo
            db.userDao().insert(newUser)
        }
    }
}