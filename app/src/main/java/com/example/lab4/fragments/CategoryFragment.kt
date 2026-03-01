package com.example.lab4.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R
import kotlin.getValue
import com.example.lab4.DateModel
import com.example.lab4.MainAdapter

class CategoryFragment : Fragment() {

    private val viewModel: DateModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val controller = findNavController()
        val categories = viewModel.categories
        val adapter = MainAdapter(categories) { selectedCategory ->
            viewModel.selectCategory(selectedCategory)
            findNavController().navigate(R.id.action_categoryFragment_to_recomendationFragment)
        }


        val recyclerView = view.findViewById<RecyclerView>(R.id.rcViewCategory)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }
}