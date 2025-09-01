package com.example.manager.model

object DataStore {
    val cities: MutableList<City> = arrayListOf()

    init {
        cities.add(City("Curitiba", 1800000))
        cities.add(City("São Paulo", 1200000))
        cities.add(City("Londrina", 800000))
        cities.add(City("Curitiba", 1800000))
    }

    fun getCity(position: Int): City {
        return cities[position]
    }
    fun addCity(city: City){
        cities.add(city)
    }
    fun editCity(possition: Int, city: City){
        cities.set(possition, city)
    }
    fun delCity(position: Int){
        cities.removeAt(position)
    }
}