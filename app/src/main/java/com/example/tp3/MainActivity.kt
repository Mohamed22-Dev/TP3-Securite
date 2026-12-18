package com.example.tp3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tp3.databinding.ActivityMainBinding
import com.example.tp3.ui.adapter.ViewPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = ViewPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Ex 1: Utilisateurs"
                1 -> "Ex 2: Créer Article"
                2 -> "Ex 3: Supprimer"
                else -> "Exercice ${position + 1}"
            }
        }.attach()
    }
}
