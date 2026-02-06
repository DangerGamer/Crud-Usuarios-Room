package com.dm.crudusuariolocal.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.domain.usecase.DeleteUserUseCase
import com.dm.localcrudusuarios.domain.usecase.GetUsuarioByFilterUseCase
import com.dm.localcrudusuarios.domain.usecase.GetUsuarioUseCase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class UsuarioViewModel(
    private val getUsuarioUseCase: GetUsuarioUseCase,
    private val getUsuarioByFilterUseCase: GetUsuarioByFilterUseCase,
    private val  deleteUserUseCase: DeleteUserUseCase
) : ViewModel(){

    private val _usuarios = MutableLiveData<List<UsuarioModel>>()
    val usuarios: LiveData<List<UsuarioModel>> = _usuarios

    private val _error = MutableLiveData<Boolean>()
    val error: LiveData<Boolean> = _error

    fun getUsuarios(){
        viewModelScope.launch {
            try {
                getUsuarioUseCase().collectLatest { list ->
                    _usuarios.postValue(list)
                }
            } catch (e: Exception){
                _error.value = true
                e.printStackTrace()
            }
        }
    }

    fun getUsuariosByFilter(filter: String){
        viewModelScope.launch {
            try {
                getUsuarioByFilterUseCase(filter).collectLatest { list ->
                    _usuarios.postValue(list)
                }
            } catch (e: Exception){
                _error.value = true
                e.printStackTrace()
            }
        }
    }
}