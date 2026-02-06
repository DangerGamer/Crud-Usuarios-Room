package com.dm.crudusuariolocal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuario")
data class UsuarioEntity (
    @PrimaryKey(autoGenerate = true)
    val usu_id: Int = 0,
    val usu_nombre: String,
    val usu_papellido: String,
    val usu_sapellido: String,
    val usu_direccion: String,
    val usu_telefono: String,
    val usu_correo: String,
    val usu_genero: String
)

