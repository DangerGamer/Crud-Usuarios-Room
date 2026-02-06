package com.dm.localcrudusuarios.domain.usecase

import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow

class GetUsuarioByFilterUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(filter: String) : Flow<List<UsuarioModel>>{
        return repository.getUsuarioByFilter(filter)
    }
}