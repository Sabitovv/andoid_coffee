package com.banquemisr.coffeeapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class AboutPageActivity : AppCompatActivity() {
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
