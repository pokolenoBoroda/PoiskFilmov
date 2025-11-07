package com.example.myapplication

class Movie {
    var name = String()
    var genre = String()
    var rating: Double = 0.0
    var desc = String()

    fun getNameM(): String {
        return name
    }
    fun setNameM(input: String) {
        name = input
    }
    fun getGenreM(): String {
        return genre
    }
    fun setGenreM(input: String) {
        genre = input

    }fun getRatingM(): Double {
        return rating
    }
    fun setRatingM(input: Double) {
        rating = input

    }fun getDescM(): String {
        return desc
    }
    fun setDescM(input: String) {
        desc = input
    }
}