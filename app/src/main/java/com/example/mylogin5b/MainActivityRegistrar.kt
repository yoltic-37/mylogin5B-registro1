package com.example.mylogin5b

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5b.databinding.ActivityMainRegistrarBinding

class MainActivityRegistrar : AppCompatActivity() {

    // Vincular vista Activity Main Registrar
    private lateinit var bindingRegis: ActivityMainRegistrarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingRegis = ActivityMainRegistrarBinding.inflate(layoutInflater)
        val view = bindingRegis.root
        setContentView(view)

        // --- INICIO DEL CÓDIGO DEL PASO 3 ---

        // 1. Creamos la conexión a la BD
        val dbServicios = DBHelperUsuario(this)

        // 2. Configuramos el listener para el botón "Guardar" (o Registrar)
        bindingRegis.btnRegistrar.setOnClickListener {
            // Abrimos la BD en modo escritura
            val db = dbServicios.writableDatabase

            // Tomamos los valores de las cajas de texto
            val user = bindingRegis.txtNewUsuario.text.toString()
            val pass = bindingRegis.txtNewPassword.text.toString()
            val corr = bindingRegis.txtCorreo.text.toString()
            val nom = bindingRegis.txtNombre.text.toString()

            // Creamos un contenedor de valores para insertar en la BD
            val newReg = ContentValues()
            newReg.put("userLogin", user)
            newReg.put("userPass", pass)
            newReg.put("userEmail", corr)
            newReg.put("userNombre", nom)

            // Insertamos el nuevo registro en la tabla "usuarios"
            val res = db.insert("usuarios", null, newReg)

            // Cerramos la conexión a la BD
            db.close()

            // Evaluamos si el registro fue exitoso
            if (res.toInt() == -1) {
                // Si 'res' es -1, hubo un error
                Toast.makeText(this, "No se pudo registrar el usuario", Toast.LENGTH_LONG).show()
            } else {
                // Si fue exitoso, limpiamos los campos y mostramos un mensaje
                Toast.makeText(this, "Usuario registrado con éxito", Toast.LENGTH_LONG).show()
                bindingRegis.txtNewUsuario.text.clear()
                bindingRegis.txtNewPassword.text.clear()
                bindingRegis.txtCorreo.text.clear()
                bindingRegis.txtNombre.text.clear()

                // Opcional: Regresar a la pantalla de Login
                val intentLogin = Intent(this, MainActivity::class.java)
                startActivity(intentLogin)
            }
        }

        // --- FIN DEL CÓDIGO DEL PASO 3 ---

        // Tu código para el botón Cancelar (está correcto)
        bindingRegis.btnCancelar.setOnClickListener {
            val intentPrinci = Intent(this, MainActivity::class.java)
            startActivity(intentPrinci)
        }
    }
}