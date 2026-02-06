package com.dm.crudusuariolocal.presentation.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dm.crudusuariolocal.domain.repository.UsuarioRepository
import com.dm.crudusuariolocal.domain.usecase.CreateUserUseCase
import com.dm.crudusuariolocal.domain.usecase.DeleteUserUseCase
import com.dm.crudusuariolocal.domain.usecase.GetByIdUseCase
import com.dm.crudusuariolocal.domain.usecase.UpdateUserUseCase
import com.dm.crudusuariolocal.presentation.viewmodel.AdministrarUsuarioViewModel
import com.dm.crudusuariolocal.presentation.viewmodel.UsuarioViewModel
import com.dm.localcrudusuarios.domain.usecase.GetUsuarioByFilterUseCase
import com.dm.localcrudusuarios.domain.usecase.GetUsuarioUseCase

class AdministrarUsuarioViewModelFactory(
    private val repository: UsuarioRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AdministrarUsuarioViewModel(
            GetByIdUseCase(repository),
            CreateUserUseCase(repository),
            UpdateUserUseCase(repository)
        ) as T
    }
}