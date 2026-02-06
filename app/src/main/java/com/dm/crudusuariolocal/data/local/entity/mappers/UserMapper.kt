package com.dm.crudusuariolocal.data.local.entity.mappers

import com.dm.crudusuariolocal.data.local.entity.UsuarioEntity
import com.dm.crudusuariolocal.domain.model.UsuarioModel


///El mapper se usa para pasar la informacion del modelo a datos que la entity pueda interpretar para insercion en la base de datos y viceversa

fun UsuarioEntity.toDomain() = UsuarioModel(
    usu_id = usu_id,
    usu_nombre = usu_nombre,
    usu_papellido = usu_papellido,
    usu_sapellido = usu_sapellido,
    usu_direccion = usu_direccion,
    usu_telefono = usu_telefono,
    usu_correo = usu_correo,
    usu_genero = usu_genero
)

fun UsuarioModel.toEntity() = UsuarioEntity(
    usu_id = usu_id,
    usu_nombre = usu_nombre,
    usu_papellido = usu_papellido,
    usu_sapellido = usu_sapellido,
    usu_direccion = usu_direccion,
    usu_telefono = usu_telefono,
    usu_correo = usu_correo,
    usu_genero = usu_genero
)