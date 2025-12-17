package com.banquemisr.coffeeapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.banquemisr.coffeeapp.adapter.CoffeeItem
import com.banquemisr.coffeeapp.data.CoffeeRepository
import kotlinx.coroutines.launch

class MainView(private val repository: CoffeeRepository) : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Welcome"
    }
    val text: LiveData<String> = _text
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _coffeeList = MutableLiveData<List<CoffeeItem>>()
    val coffeeList: LiveData<List<CoffeeItem>> = _coffeeList

    private val _userEmail = MutableLiveData<String?>()
    val userEmail: LiveData<String?> = _userEmail

    private val _purchaseHistory = MutableLiveData<String?>()
    val purchaseHistory: LiveData<String?> = _purchaseHistory

    fun fetchCoffeeFromApi() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val list = repository.getRemoteCoffee()
                _coffeeList.value = list
            } catch (e: Exception) {
                _coffeeList.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun checkUserSession(pref: android.content.SharedPreferences) {
        val isLoggedIn = pref.getBoolean("is_logged_in", false)
        if (isLoggedIn) {
            _userEmail.value = pref.getString("saved_email", "User")
            _purchaseHistory.value = pref.getString("purchase_history", "Empty")
        } else {
            _userEmail.value = null
        }
    }

}