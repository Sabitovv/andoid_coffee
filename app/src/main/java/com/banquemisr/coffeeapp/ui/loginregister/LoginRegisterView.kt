package com.banquemisr.coffeeapp.ui.loginregister

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginRegisterView : ViewModel() {

    fun validateRegistration(name: String, email: String, pass: String): String? {
        if (name.isEmpty()) return "name should not be empty"
        if (email.isEmpty()) return "email should not be empty"

        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        if (!email.matches(emailPattern.toRegex())) return "invalid email"

        if (pass.length < 6) return "password should be at least 6 characters"

        return null
    }

    private val _text = MutableLiveData<String>().apply {
        value = "Don't have an account? Register now."
    }
    val text: LiveData<String> = _text
}