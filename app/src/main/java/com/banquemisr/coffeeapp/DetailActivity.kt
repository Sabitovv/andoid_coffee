package com.Way.submissionkokas

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.yudhae.submissionkokas.R

class DetailActivity : AppCompatActivity() {

    private lateinit var photoMain: ImageView
    private lateinit var photoSplash: ImageView
    private lateinit var name: TextView
    private lateinit var nameDetail: TextView
    private lateinit var description: TextView

    companion object {
        const val EXTRA_PHOTO = "extra_photo"
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_NAME_DETAIL = "extra_name_detail"
        const val EXTRA_DESCRIPTION = "extra_description"
        const val EXTRA_PRICE = "extra_price"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.title = intent.getStringExtra(EXTRA_NAME)

        photoMain = findViewById(R.id.img_character_main)
        photoSplash = findViewById(R.id.img_character_splash)
        name = findViewById(R.id.text_character_name)
        nameDetail = findViewById(R.id.text_weapon)
        description = findViewById(R.id.text_vision)

        Glide.with(this)
            .load(intent.getStringExtra(EXTRA_PHOTO))
            .into(photoMain)

        Glide.with(this)
            .load(intent.getStringExtra(EXTRA_PHOTO))
            .into(photoSplash)

        val price = intent.getStringExtra(EXTRA_PRICE)
        val desc = intent.getStringExtra(EXTRA_DESCRIPTION)
        if (price != null) {
            description.text = "Price: $price\n\n$desc"
        } else {
            description.text = desc
        }

        name.text = intent.getStringExtra(EXTRA_NAME)
        nameDetail.text = intent.getStringExtra(EXTRA_NAME_DETAIL)
        description.text = intent.getStringExtra(EXTRA_DESCRIPTION)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val btnBuy: Button = findViewById(R.id.btn_buy_detail)
        val name = intent.getStringExtra("extra_name")
        val price = intent.getStringExtra("extra_price")
        btnBuy.text = "Buy Now ($price)"
        btnBuy.setOnClickListener {
            Toast.makeText(this, "You bought $name", Toast.LENGTH_SHORT).show()
        }
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            else -> super.onOptionsItemSelected(item)
        }
        return super.onOptionsItemSelected(item)
    }
}