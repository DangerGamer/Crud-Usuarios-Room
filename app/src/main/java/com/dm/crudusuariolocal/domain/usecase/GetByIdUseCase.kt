package com.dm.crudusuariolocal.domain.usecase

import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow

class GetByIdUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(id: Int) : Flow<UsuarioModel> {
        return repository.getUsuarioById(id)
    }
}