package com.banquemisr.coffeeapp.ui.loginregister

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.banquemisr.coffeeapp.databinding.FragmentLoginRegisterBinding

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

        binding.btnRegister.setOnClickListener {
            if (binding.editTextName.visibility == View.GONE) {
                binding.editTextName.visibility = View.VISIBLE
                binding.btnLogin.visibility = View.GONE
                binding.btnRegister.text = "Create account"
            } else {
                val name = binding.editTextName.text.toString().trim()
                val email = binding.editTextEmail.text.toString().trim()
                val pass = binding.editTextTextPassword.text.toString().trim()

                if (name.isNotEmpty() && email.isNotEmpty() && pass.length >= 6) {
                    pref.edit()
                        .putString("saved_name", name)
                        .putString("saved_email", email)
                        .putString("saved_pass", pass)
                        .apply()

                    Toast.makeText(context, "Registration successful", Toast.LENGTH_SHORT).show()

                    binding.editTextName.visibility = View.GONE
                    binding.btnLogin.visibility = View.VISIBLE
                    binding.btnRegister.text = "REGISTER"
                } else {
                    if (pass.length < 6) Toast.makeText(context, "password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                    else Toast.makeText(context, "fill all fields", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.editTextEmail.text.toString().trim()
            val pass = binding.editTextTextPassword.text.toString().trim()
            val savedEmail = pref.getString("saved_email", null)
            val savedPass = pref.getString("saved_pass", null)

            if (email == savedEmail && pass == savedPass && !email.isNullOrEmpty()) {
                pref.edit().putBoolean("is_logged_in", true).apply()
                checkAuthStatus(pref)
            } else {
                Toast.makeText(context, "invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnLogout.setOnClickListener {
            pref.edit().putBoolean("is_logged_in", false).apply()
            checkAuthStatus(pref)
            Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
        }
    }

    private fun checkAuthStatus(pref: SharedPreferences) {
        val isLoggedIn = pref.getBoolean("is_logged_in", false)
        val email = pref.getString("saved_email", "User")

        val view = activity?.currentFocus
        if (view != null) {
            val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }

        if (isLoggedIn) {
            binding.profileLayout.visibility = View.VISIBLE
            binding.tvProfileName.text = "profile name: $email"

            binding.imageView3.visibility = View.GONE
            binding.editTextName.visibility = View.GONE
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