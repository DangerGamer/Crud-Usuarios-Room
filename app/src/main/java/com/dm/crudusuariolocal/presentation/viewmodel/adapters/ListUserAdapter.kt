package com.dm.crudusuariolocal.presentation.viewmodel.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.dm.crudusuariolocal.R
import com.dm.crudusuariolocal.domain.model.UsuarioModel
import com.dm.crudusuariolocal.presentation.view.AdministrarUsuarioActivity

class ListUserAdapter(
    private val context: Context,
    private var users: List<UsuarioModel>
) : RecyclerView.Adapter<ListUserAdapter.UserViewHolder>() {

    inner class UserViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val ivUser: ImageView = view.findViewById(R.id.ivUser)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvEmail: TextView = view.findViewById(R.id.tvEmail)
        val tvTelefono: TextView = view.findViewById(R.id.tvTelefono)
        val tvDireccion: TextView = view.findViewById(R.id.tvDireccion)
        val ivEditar: ImageView = view.findViewById(R.id.ivEditar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.ly_item_usuario, parent, false)
        return UserViewHolder(view)
    }

    override fun getItemCount(): Int = users.size

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.tvName.text = """${user.usu_nombre} ${user.usu_papellido} ${user.usu_sapellido}"""
        holder.tvEmail.text = user.usu_correo
        holder.tvTelefono.text = user.usu_telefono
        holder.tvDireccion.text = user.usu_direccion

        holder.ivEditar.setOnClickListener {
            val intent = Intent(context, AdministrarUsuarioActivity::class.java)
            intent.putExtra("id_usuario", user.usu_id)
            intent.putExtra("crud", "editar")
            context.startActivity(intent)
        }
    }

    fun updateUsuarios(newUsers: List<UsuarioModel>) {
        users = newUsers
        notifyDataSetChanged()
    }

}