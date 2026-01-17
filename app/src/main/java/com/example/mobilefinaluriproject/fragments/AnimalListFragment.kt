package com.example.mobilefinaluriproject.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobilefinaluriproject.MainActivity
import com.example.mobilefinaluriproject.adapters.AnimalAdapter
import com.example.mobilefinaluriproject.data.AnimalDatabase
import com.example.mobilefinaluriproject.data.SampleData
import com.example.mobilefinaluriproject.databinding.FragmentAnimalListBinding

class AnimalListFragment : Fragment() {
    private var _binding: FragmentAnimalListBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AnimalAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnimalListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        loadAnimals()
    }

    private fun setupRecyclerView() {
        adapter = AnimalAdapter { animal ->
            (activity as MainActivity).showAnimalDetails(animal.id)
        }
        
        binding.recyclerViewAnimals.layoutManager = LinearLayoutManager(context)
        binding.recyclerViewAnimals.adapter = adapter
    }

    private fun loadAnimals() {
        val database = AnimalDatabase.getDatabase(requireContext())
        val dao = database.animalDao()
        
        // Insert sample data if database is empty
        val existingAnimals = dao.getAllAnimals()
        if (existingAnimals.isEmpty()) {
            dao.insertAll(SampleData.getAquaticAnimals())
        }
        
        // Load and display animals
        val animals = dao.getAllAnimals()
        adapter.submitList(animals)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}