package com.example.userappviews.ui.homeScreen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userappviews.data.model.User
import com.example.userappviews.databinding.ItemUserBinding

class UserListAdapter(private var users: List<User> = emptyList()): RecyclerView.Adapter<UserListAdapter.UserViewHolder>(){
    // Usamos el binding generado para el item
    class UserViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        with(holder.binding) {
            tvUserName.text = user.name
            tvUserEmail.text = user.email
            tvUserPhone.text = user.phone
        }
    }

    override fun getItemCount(): Int = users.size

    fun updateList(newList: List<User>) {
        users = newList
        notifyDataSetChanged() // Para apps simples está bien, luego veremos DiffUtil
    }
}