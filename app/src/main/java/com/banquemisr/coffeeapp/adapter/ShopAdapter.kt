package com.Way.submissionkokas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.findFragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.yudhae.submissionkokas.R
import com.yudhae.submissionkokas.databinding.ItemRowItemmenuBinding

class ShopAdapter(private val listShops: ArrayList<ShopItem>) :
    RecyclerView.Adapter<ShopAdapter.ShopViewHolder>() {

    class ShopViewHolder(val binding: ItemRowItemmenuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopViewHolder {
        val binding = ItemRowItemmenuBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ShopViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ShopViewHolder, position: Int) {
        val shop = listShops[position]

        holder.binding.tvShopName.text = shop.name
        holder.binding.tvRating.text = "⭐ ${shop.rating}"
        holder.binding.tvDistance.text = "${shop.distance} км"
        holder.binding.tvAvgPrice.text = "Средний чек: ${shop.avgPrice} ₸"

        holder.itemView.setOnClickListener {
            // Находим контроллер навигации и переключаемся на фрагмент напитков
            val navController = holder.itemView.findFragment<Fragment>().findNavController()

            // Используй ID, который у тебя прописан в mobile_navigation.xml для напитков
            // Судя по твоему коду MainActivity, это R.id.nav_minuman
            navController.navigate(R.id.nav_minuman)
        }
    }

    override fun getItemCount(): Int = listShops.size
}