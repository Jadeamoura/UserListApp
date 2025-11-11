package com.example.userlistapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.userlistapp.databinding.ItemUserBinding

class UserAdapter(
    private val items: MutableList<User>
) : RecyclerView.Adapter<UserAdapter.UserVH>() {

    inner class UserVH(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserVH {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserVH(binding)
    }

    override fun onBindViewHolder(holder: UserVH, position: Int) {
        val item = items[position]
        with(holder.binding) {
            tvName.text = item.name
            tvEmail.text = item.email
            tvPhone.text = item.phone
            root.setOnClickListener {
                Toast.makeText(root.context, "You selected ${item.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = items.size

    fun setData(newItems: List<User>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
