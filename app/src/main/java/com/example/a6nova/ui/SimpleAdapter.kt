package com.example.a6nova.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a6nova.databinding.ItemSimpleBinding

class SimpleTextAdapter(
    private val items: List<String>
) : RecyclerView.Adapter<SimpleTextAdapter.TextViewHolder>() {

    class TextViewHolder(
        val binding: ItemSimpleBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TextViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSimpleBinding.inflate(inflater, parent, false)
        return TextViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TextViewHolder, position: Int) {
        holder.binding.tvText.text = items[position]
    }

    override fun getItemCount(): Int = items.size
}
