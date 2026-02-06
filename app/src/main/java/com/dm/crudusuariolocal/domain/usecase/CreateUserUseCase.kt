package com.dm.crudusuariolocal.domain.usecase

import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository

class CreateUserUseCase(
    private val repository: UsuarioRepository
) {
    suspend operator fun invoke(usuarioModel: UsuarioModel){
        repository.insertUsuario(usuarioModel)
    }
}