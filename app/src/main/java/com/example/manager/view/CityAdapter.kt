package com.example.manager.view

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.manager.databinding.AdapterCitiesBinding

class CityAdapter: RecyclerView.Adapter<CityAdapter.CityHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CityHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: CityHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    inner class CityHolder(var binding: AdapterCitiesBinding): RecyclerView.ViewHolder(binding.root)
}