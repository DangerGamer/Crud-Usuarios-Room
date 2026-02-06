package com.dm.crudusuariolocal.presentation.view

import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dm.crudusuariolocal.R
import com.dm.crudusuariolocal.data.repositoryImp.UsuarioRepositoryImplementation
import com.dm.crudusuariolocal.databinding.ActivityAdministrarUsuarioBinding
import com.dm.crudusuariolocal.domain.App
import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.presentation.factory.AdministrarUsuarioViewModelFactory
import com.dm.crudusuariolocal.presentation.viewmodel.AdministrarUsuarioViewModel
import com.dm.crudusuarios.ui.view.alerts.AlertaExito

class AdministrarUsuarioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdministrarUsuarioBinding
    private lateinit var viewModel: AdministrarUsuarioViewModel

    private var crud = ""
    private var genero = ""
    private var id_usuario = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdministrarUsuarioBinding.inflate((layoutInflater))
        setContentView(binding.root)

        val app = application as App
        val usuarioDao = app.database.usuarioDao()
        val repository = UsuarioRepositoryImplementation(usuarioDao)
        val factory = AdministrarUsuarioViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AdministrarUsuarioViewModel::class.java]

        id_usuario = intent.getIntExtra("id_usuario", +1)
        crud = intent.getStringExtra("crud").toString()
        initUi()
    }

    private fun initUi() {
        if(crud.equals("crear")){
            binding.tvTitulo.text = "Crear usuario"
        }else{
            binding.tvTitulo.text = "Editar datos personales"
            viewModel.getUserByid(id_usuario)
        }

        viewModel.usuario.observe(this){ usuario ->
            mostrarDatos(usuario)
        }

        viewModel.created.observe(this) { created ->
            if (created) {
                AlertaExito(this, getString(R.string.usuario_creado)){
                    setResult(RESULT_OK)
                    finish()
                }.mostrar()
            }
        }

        viewModel.updated.observe(this) { updated ->
            if (updated) {
                AlertaExito(this, getString(R.string.registro_actualizado)) {
                    setResult(RESULT_OK)
                    finish()
                }.mostrar()
            }
        }

        val opcionesGenero = listOf("Masculino", "Femenino")
        val generoAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            opcionesGenero
        )
        binding.etGenero.setAdapter(generoAdapter)
        binding.etGenero.setOnClickListener {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(binding.etGenero.windowToken, 0)
            binding.etGenero.showDropDown()
        }

        binding.btnGuardarEditar.setOnClickListener {
            val generoSeleccionado = when (binding.etGenero.text.toString()) {
                "Masculino" -> "M"
                "Femenino" -> "F"
                else -> ""
            }

            val usuarioModel = UsuarioModel(
                id_usuario,
                binding.etNombre.text.toString(),
                binding.etPrimerApellido.text.toString(),
                binding.etSegundoApellido.text.toString(),
                binding.etDireccion.text.toString(),
                binding.etTelefono.text.toString(),
                binding.etCorreo.text.toString(),
                generoSeleccionado
            )

            if (crud.equals("crear")) {
                viewModel.createUser(usuarioModel)
            } else {
                viewModel.updateUser(usuarioModel)
            }
        }
    }

    private fun mostrarDatos(user: UsuarioModel) {
        //name = user.usu_icono
        //binding.ivLogoUsuario.setImageResource(iconos[user.usu_icono] ?: R.drawable.galeria)
        binding.etNombre.setText(user.usu_nombre)
        binding.etPrimerApellido.setText(user.usu_papellido)
        binding.etSegundoApellido.setText(user.usu_sapellido)
        binding.etDireccion.setText(user.usu_direccion)
        binding.etTelefono.setText(user.usu_telefono)
        binding.etCorreo.setText(user.usu_correo)

        genero = user.usu_genero
        val generoTexto = when (user.usu_genero) {
            "M" -> "Masculino"
            "F" -> "Femenino"
            else -> ""
        }
        binding.etGenero.setText(generoTexto, false)
    }
}