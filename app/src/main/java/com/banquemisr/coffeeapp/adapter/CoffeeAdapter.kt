package com.Way.submissionkokas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.yudhae.submissionkokas.databinding.ItemRowItemmenuBinding

class CoffeeAdapter(private val listCoffee: ArrayList<CoffeeItem>) :
    RecyclerView.Adapter<CoffeeAdapter.ListViewHolder>() {

    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    fun setData(newList: List<CoffeeItem>) {
        this.listCoffee.clear()
        this.listCoffee.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemRowItemmenuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val coffee = listCoffee[position]

        holder.binding.tvShopName.text = coffee.name
        holder.binding.tvAvgPrice.text = coffee.description
        holder.binding.tvRating.text = "⭐ 5.0"

        Glide.with(holder.itemView.context)
            .load(coffee.photo)
            .into(holder.binding.imgShop)

        holder.itemView.setOnClickListener {
            onItemClickCallback?.onItemClicked(listCoffee[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listCoffee.size

    class ListViewHolder(val binding: ItemRowItemmenuBinding) : RecyclerView.ViewHolder(binding.root)

    interface OnItemClickCallback {
        fun onItemClicked(coffeeItem: CoffeeItem)
    }
}