package com.Way.submissionkokas.ui.menu

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.Way.submissionkokas.DetailActivity
import com.Way.submissionkokas.adapter.CoffeeItem
import com.Way.submissionkokas.adapter.CoffeeAdapter
import com.yudhae.submissionkokas.R
import com.yudhae.submissionkokas.databinding.FragmentMinumanBinding

class MenuFragment : Fragment() {
    private var _binding: FragmentMinumanBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val gridViewModel =
            ViewModelProvider(this)[MenuView::class.java]

        _binding = FragmentMinumanBinding.inflate(inflater, container, false)
        binding.root

        val textView: TextView = binding.textItemMinuman
        gridViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }

        val view = inflater.inflate(R.layout.fragment_home, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_heroes)

        val adapter = CoffeeAdapter(getListHeroes())
        recyclerView.adapter = adapter
        recyclerView.layoutManager = GridLayoutManager(context,2)

        adapter.setOnItemClickCallback(object : CoffeeAdapter.OnItemClickCallback {
            override fun onItemClicked(coffeeItem: CoffeeItem) {
                showSelectedHero(coffeeItem)
            }
        })

        return view

    }

    private fun getListHeroes(): ArrayList<CoffeeItem> {
        val dataName = resources.getStringArray(R.array.menu_coffee)
        val dataDescription = resources.getStringArray(R.array.menu_coffee_desc)
        val dataPhoto = resources.getStringArray(R.array.data_photo)
        val dataPrice = resources.getStringArray(R.array.data_price)
        val listData = ArrayList<CoffeeItem>()
        val minLength = minOf(dataName.size, dataDescription.size, dataPhoto.size, dataPrice.size)
        for (i in 0 until minLength) {
            val coffeeItem = CoffeeItem(dataName[i], dataDescription[i], dataPhoto[i], dataPrice[i])
            listData.add(coffeeItem)
        }
        return listData
    }

    private fun showSelectedHero(coffeeItem: CoffeeItem) {
        val characterDetailIntent = Intent(requireContext(), DetailActivity::class.java)
        characterDetailIntent.putExtra("extra_name", coffeeItem.name)
        characterDetailIntent.putExtra("extra_name_detail", coffeeItem.name)
        characterDetailIntent.putExtra("extra_photo", coffeeItem.photo)
        characterDetailIntent.putExtra("extra_description", coffeeItem.description)
        characterDetailIntent.putExtra("extra_price", coffeeItem.price)
        startActivity(characterDetailIntent)
        Toast.makeText(requireActivity(), "You choose " + coffeeItem.name, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}