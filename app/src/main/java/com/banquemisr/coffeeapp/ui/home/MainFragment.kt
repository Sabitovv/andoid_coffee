package com.Way.submissionkokas.ui.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.Way.submissionkokas.DetailActivity
import com.Way.submissionkokas.adapter.CoffeeItem
import com.Way.submissionkokas.adapter.CoffeeAdapter
import com.yudhae.submissionkokas.databinding.FragmentHomeBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val homeViewModel: MainView by viewModel()

    private lateinit var coffeeAdapter: CoffeeAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView() // Настраиваем список один раз
        setupObservers()

        homeViewModel.fetchCoffeeFromApi() // Загружаем данные
    }

    private fun setupRecyclerView() {
        // 2. Инициализируем адаптер с пустым списком
        coffeeAdapter = CoffeeAdapter(arrayListOf())
        binding.rvHeroes.apply {
            adapter = coffeeAdapter
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true) // Помогает производительности
        }

        coffeeAdapter.setOnItemClickCallback(object : CoffeeAdapter.OnItemClickCallback {
            override fun onItemClicked(coffeeItem: CoffeeItem) {
                showSelectedHero(coffeeItem)
            }
        })
    }

    private fun setupObservers() {
        // Наблюдаем за приветственным текстом
        homeViewModel.text.observe(viewLifecycleOwner) {
            binding.textHome.text = it
        }

        homeViewModel.coffeeList.observe(viewLifecycleOwner) { list ->
            if (list != null) {
                coffeeAdapter.setData(list)
            }
        }

        // Наблюдаем за состоянием пользователя
        homeViewModel.userEmail.observe(viewLifecycleOwner) { email ->
            if (email != null) {
                binding.homeProfileLayout.visibility = View.VISIBLE
                binding.textHome.visibility = View.GONE
                binding.tvHomeName.text = email
            } else {
                binding.homeProfileLayout.visibility = View.GONE
                binding.textHome.visibility = View.VISIBLE
                binding.textHome.text = "Please login to make purchases."
            }
        }

        homeViewModel.purchaseHistory.observe(viewLifecycleOwner) { history ->
            binding.tvHomeHistory.text = history ?: "Empty"
        }
    }

    override fun onResume() {
        super.onResume()
        val pref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        homeViewModel.checkUserSession(pref)
    }

    private fun showSelectedHero(coffeeItem: CoffeeItem) {
        val intent = Intent(requireContext(), DetailActivity::class.java).apply {
            putExtra("extra_name", coffeeItem.name)
            putExtra("extra_photo", coffeeItem.photo)
            putExtra("extra_description", coffeeItem.description)
            putExtra("extra_price", coffeeItem.price)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}