package com.example.manager.model

class City {
    var name: String,
    var people: Int
}{
    constructor(): this("", 0)
    constructor(name: String): this(name, 0)
}