package com.dm.crudusuariolocal.presentation.view

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.dm.crudusuariolocal.data.repositoryImp.UsuarioRepositoryImplementation
import com.dm.crudusuariolocal.databinding.ActivityHomeBinding
import com.dm.crudusuariolocal.domain.App
import com.dm.crudusuariolocal.presentation.factory.UsuarioViewModelFactory
import com.dm.crudusuariolocal.presentation.viewmodel.UsuarioViewModel
import com.dm.crudusuariolocal.presentation.viewmodel.adapters.ListUserAdapter

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var viewModel: UsuarioViewModel
    private lateinit var adapter: ListUserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUi()
    }

    private fun initUi() {
        val app = application as App
        val usuarioDao = app.database.usuarioDao()
        val repository = UsuarioRepositoryImplementation(usuarioDao)
        val factory = UsuarioViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[UsuarioViewModel::class.java]

        binding.etSearch.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}

            override fun afterTextChanged(p0: Editable?) {
                viewModel.getUsuariosByFilter(p0.toString())
            }
        })

        binding.btnAgendar.setOnClickListener { view ->
            val intent = Intent(this, AdministrarUsuarioActivity::class.java)
            intent.putExtra("crud","crear")
            intent.putExtra("id_usuario", viewModel.usuarios.value?.size ?: 0)
            startActivity(intent)
        }

        adapter = ListUserAdapter(this, emptyList())
        binding.rvUsuarios.layoutManager = LinearLayoutManager(this)
        binding.rvUsuarios.adapter = adapter

        viewModel.usuarios.observe(this){ usuarios ->
            adapter.updateUsuarios(usuarios)
            binding.swipeRefresh.isRefreshing = false
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.getUsuarios()
        }

        viewModel.getUsuarios()
    }
}