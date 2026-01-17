package com.ajay.interviewprepapp.users_list_screen.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ajay.interviewprepapp.R
import com.ajay.interviewprepapp.databinding.ItemUserBinding
import com.ajay.interviewprepapp.model.User
import com.bumptech.glide.Glide

class UsersListAdapter(private val onUserClick: (User) -> Unit) : ListAdapter<User, UsersListAdapter.UserViewHolder>(DIFF_CALLBACK) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User) {
            Glide.with(binding.imgAvatar)
                .load(user.image)
                .into(binding.imgAvatar)

            val stringBuilder = StringBuilder()
            stringBuilder.append(itemView.context.getString(R.string.name))
            stringBuilder.append(" ")
            stringBuilder.append(user.firstName)
            stringBuilder.append(" ")
            stringBuilder.append(user.lastName)
            binding.txtName.text = stringBuilder.toString()

            stringBuilder.clear()
            stringBuilder.append(itemView.context.getString(R.string.age))
            stringBuilder.append(" ")
            stringBuilder.append(user.age)
            binding.txtAge.text = stringBuilder.toString()

            binding.root.setOnClickListener {
                onUserClick(user)
            }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<User>() {
            override fun areItemsTheSame(
                oldItem: User,
                newItem: User
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: User,
                newItem: User
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}