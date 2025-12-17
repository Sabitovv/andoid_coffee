package com.banquemisr.coffeeapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.banquemisr.coffeeapp.adapter.CoffeeAdapter
import com.banquemisr.coffeeapp.adapter.CoffeeItem
import com.banquemisr.coffeeapp.databinding.ActivityDrinksBinding

class DrinksActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDrinksBinding
    private lateinit var coffeeAdapter: CoffeeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDrinksBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val shopName = intent.getStringExtra("SHOP_NAME") ?: "Menu"

        supportActionBar?.title = shopName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupRecyclerView()
    }
    private fun setupRecyclerView() {
        val coffeeList = arrayListOf(
            CoffeeItem(
                "1",
                "Cappuccino",
                "Classic coffee drink",
                "https://example.com/cap.jpg"
            ),
            CoffeeItem("2", "Latte", "Lots of milk and delicate foam", "https://example.com/latte.jpg"),
            CoffeeItem("3", "Americano", "Strong black coffee", "https://example.com/ame.jpg"),
            CoffeeItem("4", "Raf", "Creamy vanilla flavor", "https://example.com/raf.jpg")
        )

        coffeeAdapter = CoffeeAdapter(coffeeList)

        binding.rvDrinks.apply {
            layoutManager = LinearLayoutManager(this@DrinksActivity)
            adapter = coffeeAdapter
        }
    }
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}