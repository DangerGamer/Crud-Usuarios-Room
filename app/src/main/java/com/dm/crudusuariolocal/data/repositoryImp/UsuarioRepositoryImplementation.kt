package com.dm.crudusuariolocal.data.repositoryImp

import com.dm.crudusuariolocal.data.local.dao.UsuarioDao
import com.dm.crudusuariolocal.data.local.entity.mappers.toDomain
import com.dm.crudusuariolocal.data.local.entity.mappers.toEntity
import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UsuarioRepositoryImplementation(
    private val usuarioDao: UsuarioDao
) : UsuarioRepository {
    override fun getUsuario(): Flow<List<UsuarioModel>> = usuarioDao.getUsuarios().map {
        list -> list.map { it.toDomain()}
    }

    override fun getUsuarioById(id: Int): Flow<UsuarioModel> {
        return usuarioDao.getUsuarioById(id).map { it.toDomain() }
    }

    override fun getUsuarioByFilter(filter: String): Flow<List<UsuarioModel>>  = usuarioDao.getUsuariosByFilter(filter).map{
        list -> list.map { it.toDomain() }
    }

    override suspend fun insertUsuario(usuarioModel: UsuarioModel) {
       usuarioDao.insetUsuario(usuarioModel.toEntity())
    }

    override suspend fun deleteUsuario(id: Int) {
        usuarioDao.deleteUsuario(id)
    }

    override suspend fun updateUsuario(usuarioModel: UsuarioModel) {
        usuarioDao.updateUsuario(usuarioModel.toEntity())
    }
}