package com.banquemisr.coffeeapp.adapter

import android.graphics.BitmapFactory
import android.util.Base64
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.findFragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.banquemisr.coffeeapp.R
import com.banquemisr.coffeeapp.databinding.ItemRowItemmenuBinding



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
        holder.binding.tvAvgPrice.text = "avarage: ${shop.avgPrice} ₸"



        holder.itemView.setOnClickListener {
            val navController =
                holder.itemView.findFragment<Fragment>().findNavController()
            navController.navigate(R.id.nav_minuman)
        }
    }


    override fun getItemCount(): Int = listShops.size
}