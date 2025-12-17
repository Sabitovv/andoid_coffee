package com.banquemisr.coffeeapp.ui.menu

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MenuView : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Sorry, this page is not available yet."
    }
    val text: LiveData<String> = _text
}