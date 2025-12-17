package com.Way.submissionkokas.ui.loginregister

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.yudhae.submissionkokas.databinding.FragmentLoginRegisterBinding

class LoginRegisterFragment : Fragment() {

    private var _binding: FragmentLoginRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val pref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        checkAuthStatus(pref)

        // Кнопка переключения на режим регистрации
        binding.btnRegister.setOnClickListener {
            if (binding.editTextName.visibility == View.GONE) {
                // Переходим в "режим регистрации": показываем поле Имя и меняем текст кнопок
                binding.editTextName.visibility = View.VISIBLE
                binding.btnLogin.visibility = View.GONE
                binding.btnRegister.text = "СОЗДАТЬ АККАУНТ"
            } else {
                // Сама логика регистрации
                val name = binding.editTextName.text.toString().trim()
                val email = binding.editTextEmail.text.toString().trim()
                val pass = binding.editTextTextPassword.text.toString().trim()

                if (name.isNotEmpty() && email.isNotEmpty() && pass.length >= 6) {
                    pref.edit()
                        .putString("saved_name", name)
                        .putString("saved_email", email)
                        .putString("saved_pass", pass)
                        .apply()

                    Toast.makeText(context, "Регистрация успешна! Теперь войдите", Toast.LENGTH_SHORT).show()

                    // Возвращаемся в режим входа
                    binding.editTextName.visibility = View.GONE
                    binding.btnLogin.visibility = View.VISIBLE
                    binding.btnRegister.text = "РЕГИСТРАЦИЯ"
                } else {
                    if (pass.length < 6) Toast.makeText(context, "Пароль должен быть от 6 символов", Toast.LENGTH_SHORT).show()
                    else Toast.makeText(context, "Заполните все поля", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Кнопка входа остается как была
        binding.btnLogin.setOnClickListener {
            val email = binding.editTextEmail.text.toString().trim()
            val pass = binding.editTextTextPassword.text.toString().trim()
            val savedEmail = pref.getString("saved_email", null)
            val savedPass = pref.getString("saved_pass", null)

            if (email == savedEmail && pass == savedPass && email.isNotEmpty()) {
                pref.edit().putBoolean("is_logged_in", true).apply()
                checkAuthStatus(pref)
            } else {
                Toast.makeText(context, "Неверные данные", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun checkAuthStatus(pref: android.content.SharedPreferences) {
        val isLoggedIn = pref.getBoolean("is_logged_in", false)
        val email = pref.getString("saved_email", "User")

        if (isLoggedIn) {
            binding.profileLayout.visibility = View.VISIBLE
            binding.tvProfileName.text = "Профиль: $email"
            binding.imageView3.visibility = View.GONE
            binding.editTextEmail.visibility = View.GONE
            binding.editTextTextPassword.visibility = View.GONE
            binding.btnLogin.visibility = View.GONE
            binding.btnRegister.visibility = View.GONE
        } else {
            binding.profileLayout.visibility = View.GONE
            binding.imageView3.visibility = View.VISIBLE
            binding.editTextEmail.visibility = View.VISIBLE
            binding.editTextTextPassword.visibility = View.VISIBLE
            binding.btnLogin.visibility = View.VISIBLE
            binding.btnRegister.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}