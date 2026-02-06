package com.dm.crudusuariolocal.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.dm.crudusuariolocal.data.local.entity.UsuarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuarioDao {
    @Query("SELECT * FROM usuario")
    fun getUsuarios(): Flow<List<UsuarioEntity>>

    @Query("SELECT * FROM usuario WHERE usu_id = :usu_id")
    fun getUsuarioById(usu_id: Int): Flow<UsuarioEntity>

    @Query("""
        SELECT * FROM usuario
        WHERE usu_nombre LIKE '%' || :filter || '%'
           OR usu_papellido LIKE '%' || :filter || '%'
           OR usu_sapellido LIKE '%' || :filter || '%'
    """)
    fun getUsuariosByFilter(filter: String): Flow<List<UsuarioEntity>>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insetUsuario(usuarioEntity: UsuarioEntity)

    @Query("DELETE FROM usuario WHERE usu_id = :usu_id")
    suspend fun deleteUsuario(usu_id: Int)

    @Update
    suspend fun updateUsuario(usuarioEntity: UsuarioEntity)
}