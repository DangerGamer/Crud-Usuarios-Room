package com.dm.crudusuariolocal.domain.usecase

import com.dm.crudusuariolocal.domain.repository.UsuarioRepository

class DeleteUserUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(id: Int?){
        requireNotNull(id){ "No se envio codigo de usuario" }
        repository.deleteUsuario(id)
    }
}