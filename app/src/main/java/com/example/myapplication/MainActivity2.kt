package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        val necha = Movie()
        necha.setNameM("Нечжа")
        necha.setRatingM(9.5)
        necha.setGenreM("Фэнтези")
        necha.setDescM("Демон и дракон")
        Log.v("name", necha.getNameM())
        Log.v("raiting", necha.getRatingM().toString())
        Log.v("genre", necha.getGenreM())
        Log.v("desc", necha.getDescM())

        val movieList = ArrayList <Movie>()
        movieList.add(necha)


        val sk8 = Movie()
        sk8.setNameM("Скейт бесконечность")
        sk8.setRatingM(8.9)
        sk8.setGenreM("Повседневность")
        sk8.setDescM("Жизнь школьника")
        Log.v("name", sk8.getNameM())
        Log.v("raiting", sk8.getRatingM().toString())
        Log.v("genre", sk8.getGenreM())
        Log.v("desc", sk8.getDescM())

        movieList.add(sk8)


        val seraph = Movie()
        seraph.setNameM("Последний серафим")
        seraph.setRatingM(9.8)
        seraph.setGenreM("Фэнтези")
        seraph.setDescM("Вампиры")
        Log.v("name", seraph.getNameM())
        Log.v("raiting", seraph.getRatingM().toString())
        Log.v("genre", seraph.getGenreM())
        Log.v("desc", seraph.getDescM())

        movieList.add(seraph)

        for(i in 0..2) {
            Log.v("Name", movieList.get(i).getNameM())
            Log.v("", movieList.get(i).getRatingM().toString())
            Log.v("", movieList.get(i).getGenreM())
            Log.v("", movieList.get(i).getDescM())

            val textFilm1 = findViewById<TextView>(R.id.necha)
            textFilm1.setText(movieList.get(0).getNameM())

            val textFilm2 = findViewById<TextView>(R.id.sk8)
            textFilm2.setText(movieList.get(1).getNameM())

            val textFilm3 = findViewById<TextView>(R.id.seraph)
            textFilm3.setText(movieList.get(2).getNameM())


            val intent = Intent(this, MainActivity::class.java)
            val button = findViewById<ImageButton>(R.id.findfilm)
            button.setOnClickListener {
                startActivity(intent)
            }
            val intent2 = Intent(this, MainActivity2::class.java)
            val button2 = findViewById<ImageButton>(R.id.profile)
            button2.setOnClickListener {
                startActivity(intent2)
            }
        }


    }
}

