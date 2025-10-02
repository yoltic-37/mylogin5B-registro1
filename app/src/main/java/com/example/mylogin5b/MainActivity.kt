package com.example.mylogin5b

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5b.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        // --- INICIO DEL CÓDIGO DEL PASO 4 ---

        // 1. Creamos la conexión a la BD
        val dbHelper = DBHelperUsuario(this)

        // 2. Configuramos el listener para el botón "Login"
        binding.btnLogin.setOnClickListener {
            // Tomamos los valores de las cajas de texto
            val loginInput = binding.txtUsuario.text.toString()
            val passInput = binding.txtPassword.text.toString()

            // Abrimos la BD en modo solo lectura
            val db = dbHelper.readableDatabase

            // Creamos los argumentos para la consulta de forma segura
            val selectionArgs = arrayOf(loginInput, passInput)

            // Creamos y ejecutamos la consulta SQL
            val cursor = db.rawQuery("SELECT * FROM usuarios WHERE userLogin = ? AND userPass = ?", selectionArgs)

            // Verificamos si la consulta devolvió algún resultado
            if (cursor.moveToFirst()) {
                // Si moveToFirst() es true, el usuario es correcto
                Toast.makeText(this, "El usuario es correcto :-)", Toast.LENGTH_SHORT).show()
            } else {
                // Si no, el usuario es inválido
                Toast.makeText(this, "Usuario Inválido :-(", Toast.LENGTH_SHORT).show()
            }

            // Es muy importante cerrar el cursor y la base de datos para liberar recursos
            cursor.close()
            db.close()
        }

        // --- FIN DEL CÓDIGO DEL PASO 4 ---

        // Tu código para el texto "Registrarse" (está correcto)
        binding.tvRegistrarse.setOnClickListener {
            val intentRegistrar = Intent(this, MainActivityRegistrar::class.java)
            startActivity(intentRegistrar)
        }
    }
}