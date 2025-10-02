package com.example.mylogin5b

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelperUsuario(context: Context) : SQLiteOpenHelper(context, DB_name, null, DB_version){

    companion object{
        private val DB_version = 1
        private val DB_name = "dbServicios"
        private val nomTable = "usuarios"
        private val keyId = "id"
        private val usrLogin = "userLogin"
        private val usrPass = "userPass"
        private val usrEmail = "userEmail"
        private val usrNombre = "userNombre"
    }

    // Variable para crear nuestra tabla [cite: 12]
    val sqlCreate: String = "CREATE TABLE $nomTable ($keyId INTEGER PRIMARY KEY,$usrLogin TEXT, $usrPass TEXT,$usrEmail TEXT,$usrNombre TEXT)"

    override fun onCreate(db: SQLiteDatabase) {
        // Ejecuta la sentencia SQL para crear la tabla [cite: 14]
        db.execSQL(sqlCreate)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Elimina la tabla si ya existe para actualizarla [cite: 14]
        db.execSQL("DROP TABLE IF EXISTS $nomTable")
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Llama a onUpgrade para degradar la versión [cite: 14]
        onUpgrade(db, oldVersion, newVersion)
    }
}