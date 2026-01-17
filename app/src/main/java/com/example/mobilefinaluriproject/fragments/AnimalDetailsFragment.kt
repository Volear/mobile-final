package com.example.mobilefinaluriproject.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mobilefinaluriproject.data.AnimalDatabase
import com.example.mobilefinaluriproject.databinding.FragmentAnimalDetailsBinding

class AnimalDetailsFragment : Fragment() {
    private var _binding: FragmentAnimalDetailsBinding? = null
    private val binding get() = _binding!!
    private var animalId: Int = -1

    companion object {
        private const val ARG_ANIMAL_ID = "animal_id"
        
        fun newInstance(animalId: Int): AnimalDetailsFragment {
            val fragment = AnimalDetailsFragment()
            val args = Bundle()
            args.putInt(ARG_ANIMAL_ID, animalId)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            animalId = it.getInt(ARG_ANIMAL_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnimalDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadAnimalDetails()
    }

    private fun loadAnimalDetails() {
        val database = AnimalDatabase.getDatabase(requireContext())
        val animal = database.animalDao().getAnimalById(animalId)
        
        animal?.let {
            binding.textAnimalName.text = "${it.emoji} ${it.name}"
            binding.textAnimalCategory.text = it.category
            binding.textAnimalDescription.text = it.description
            binding.textAnimalHabitat.text = it.habitat
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}