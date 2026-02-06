package com.dm.crudusuariolocal.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.usecase.CreateUserUseCase
import com.dm.crudusuariolocal.domain.usecase.GetByIdUseCase
import com.dm.crudusuariolocal.domain.usecase.UpdateUserUseCase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class AdministrarUsuarioViewModel(
    private val getByIdUseCase: GetByIdUseCase,
    private val createUserUseCase: CreateUserUseCase,
    private val updateUserUseCase: UpdateUserUseCase
) : ViewModel() {

    private val _usuario = MutableLiveData<UsuarioModel>()
    val usuario: LiveData<UsuarioModel> = _usuario

    private val _error = MutableLiveData<Boolean>()
    val error: LiveData<Boolean> = _error

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    private val _updated = MutableLiveData<Boolean>()
    val updated: LiveData<Boolean> = _updated

    private val _created = MutableLiveData<Boolean>()
    val created: LiveData<Boolean> = _created

    fun getUserByid(id: Int){
        viewModelScope.launch {
            try {
                getByIdUseCase(id).collectLatest { list ->
                    _usuario.postValue(list)
                }
            } catch (e: Exception){
                _error.value = true
                _message.value = e.message
                e.printStackTrace()
            }
        }
    }

    fun createUser(usuarioModel: UsuarioModel){
        viewModelScope.launch {
            try {
                createUserUseCase(usuarioModel)
                _created.value = true
            } catch (e: Exception){
                _error.value = true
                _message.value = e.message
                e.printStackTrace()
            }
        }
    }

    fun updateUser(usuarioModel: UsuarioModel){
        viewModelScope.launch {
            try {
                updateUserUseCase(usuarioModel)
                _updated.value = true
            } catch (e: Exception){
                _error.value = true
                _message.value = e.message
                e.printStackTrace()
            }
        }
    }
}