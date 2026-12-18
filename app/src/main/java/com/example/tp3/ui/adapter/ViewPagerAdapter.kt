package com.example.tp3.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.tp3.ui.fragment.Exercice1Fragment
import com.example.tp3.ui.fragment.Exercice2Fragment
import com.example.tp3.ui.fragment.Exercice3Fragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> Exercice1Fragment()
            1 -> Exercice2Fragment()
            2 -> Exercice3Fragment()
            else -> Exercice1Fragment()
        }
    }
}
