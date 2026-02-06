package com.dm.localcrudusuarios.domain.usecase

import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow

class GetUsuarioUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke() : Flow<List<UsuarioModel>> {
        return repository.getUsuario()
    }
}