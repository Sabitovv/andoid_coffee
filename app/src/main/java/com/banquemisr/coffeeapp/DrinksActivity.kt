package com.Way.submissionkokas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.Way.submissionkokas.adapter.CoffeeAdapter
import com.Way.submissionkokas.adapter.CoffeeItem
import com.yudhae.submissionkokas.databinding.ActivityDrinksBinding

class DrinksActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDrinksBinding
    private lateinit var coffeeAdapter: CoffeeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDrinksBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Получаем данные, которые мы передали из ShopAdapter
        val shopName = intent.getStringExtra("SHOP_NAME") ?: "Меню"

        supportActionBar?.title = shopName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        setupRecyclerView()
    }
    private fun setupRecyclerView() {
        // 2. Создаем список напитков (те самые из раздела Drink)
        val coffeeList = arrayListOf(
            CoffeeItem(
                "1",
                "Капучино",
                "Классический кофейный напиток",
                "https://example.com/cap.jpg"
            ),
            CoffeeItem("2", "Латте", "Много молока и нежная пенка", "https://example.com/latte.jpg"),
            CoffeeItem("3", "Американо", "Крепкий черный кофе", "https://example.com/ame.jpg"),
            CoffeeItem("4", "Раф", "Сливочный вкус с ванилью", "https://example.com/raf.jpg")
        )

        // 3. Используем CoffeeAdapter (тот, что ты уже сделал)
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