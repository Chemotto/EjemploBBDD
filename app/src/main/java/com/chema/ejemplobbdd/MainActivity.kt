package com.chema.ejemplobbdd

import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.chema.ejemplobbdd.databinding.ActivityMainBinding
import com.chema.ejemplobbdd.db.AppDatabase
import com.chema.ejemplobbdd.db.entity.User
import com.chema.ejemplobbdd.db.repo.UserRepository
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var repository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val userDao = AppDatabase.getDatabase(this).userDao()
        repository = UserRepository(userDao)

        binding.btnCreate.setOnClickListener {
            createUser()
        }

        binding.btnRead.setOnClickListener {
            readUsers()
        }

        binding.btnUpdate.setOnClickListener {
            updateUser()
        }

        binding.btnDelete.setOnClickListener {
            deleteUser()
        }
        
        // Iniciamos la observación automática al crear la actividad
        readUsers()
    }

    private fun createUser() {
        val firstName = binding.etFirstName.text.toString()
        val lastName = binding.etLastName.text.toString()
        val age = binding.etAge.text.toString()

        if (firstName.isNotBlank() && lastName.isNotBlank() && age.isNotBlank()) {
            val user = User(
                firstName = firstName, 
                lastName = lastName, 
                age = age.toInt(), 
                date = System.currentTimeMillis()
            )
            lifecycleScope.launch {
                repository.insert(user)
                hideKeyboard()
                Snackbar.make(binding.root, "Usuario Creado", Snackbar.LENGTH_SHORT).show()
                clearFields()
            }
        } else {
            hideKeyboard()
            Snackbar.make(binding.root, "Por favor, rellena todos los campos", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun readUsers() {
        lifecycleScope.launch {
            repository.allUsers.collect { users ->  //collect siempre está escuchando.
                val usersText = users.joinToString(separator = "\n") {
                    "ID: ${it.uid}, Nombre: ${it.firstName} ${it.lastName}, Edad: ${it.age}"
                }
                binding.tvResults.text = "Resultados:\n$usersText"
            }
        }
    }

    private fun updateUser() {
        val userId = binding.etUserId.text.toString()
        val firstName = binding.etFirstName.text.toString()
        val lastName = binding.etLastName.text.toString()
        val age = binding.etAge.text.toString()

        if (userId.isNotBlank() && firstName.isNotBlank() && lastName.isNotBlank() && age.isNotBlank()) {
            lifecycleScope.launch {
                val user = repository.getUserById(userId.toInt()).firstOrNull()
                user?.let {
                    it.firstName = firstName
                    it.lastName = lastName
                    it.age = age.toInt()
                    repository.update(it)
                    hideKeyboard()
                    Snackbar.make(binding.root, "Usuario Actualizado", Snackbar.LENGTH_SHORT).show()
                    clearFields()
                }
            }
        } else {
            hideKeyboard()
            Snackbar.make(binding.root, "Rellena todos los campos (incluido ID)", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun deleteUser() {
        val userIdStr = binding.etUserId.text.toString()
        if (userIdStr.isNotBlank()) {
            val userId = userIdStr.toInt()
            
            lifecycleScope.launch {
                // Primero buscamos si el usuario existe
                val user = repository.getUserById(userId).firstOrNull()
                
                if (user != null) {
                    // Si existe, mostramos el diálogo de confirmación
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Confirmar eliminación")
                        .setMessage("¿Estás seguro de que quieres eliminar al usuario ${user.firstName} ${user.lastName}?")
                        .setPositiveButton("Aceptar") { _, _ ->
                            // Si el usuario acepta, procedemos a borrar
                            lifecycleScope.launch {
                                repository.delete(user)
                                hideKeyboard()
                                Snackbar.make(binding.root, "Usuario eliminado", Snackbar.LENGTH_SHORT).show()
                                clearFields()
                            }
                        }
                        .setNegativeButton("Cancelar", null)
                        .show()
                } else {
                    hideKeyboard()
                    Snackbar.make(binding.root, "Usuario no encontrado", Snackbar.LENGTH_SHORT).show()
                }
            }
        } else {
            hideKeyboard()
            Snackbar.make(binding.root, "Por favor, introduce un ID de usuario", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun clearFields() {
        binding.etUserId.text.clear()
        binding.etFirstName.text.clear()
        binding.etLastName.text.clear()
        binding.etAge.text.clear()
    }

    private fun hideKeyboard() {
        val inputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        val view = currentFocus ?: binding.root
        inputMethodManager.hideSoftInputFromWindow(view.windowToken, 0)
    }
}