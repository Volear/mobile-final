package com.example.mobilefinaluriproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.mobilefinaluriproject.databinding.ActivityMainBinding
import com.example.mobilefinaluriproject.fragments.HomeFragment
import com.example.mobilefinaluriproject.fragments.AnimalListFragment
import com.example.mobilefinaluriproject.fragments.AnimalDetailsFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupBottomNavigation()
        
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_animals -> {
                    loadFragment(AnimalListFragment())
                    true
                }
                else -> false
            }
        }
    }
    
    fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
    
    fun showAnimalDetails(animalId: Int) {
        val fragment = AnimalDetailsFragment.newInstance(animalId)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}