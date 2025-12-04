package com.example.prakpost7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.prakpost7.databinding.ActivityDetailBinding
import com.google.gson.Gson

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val json = intent.getStringExtra("data")
        val book = Gson().fromJson(json, Book::class.java)

        binding.txtTitle.text = book.title
        binding.txtOriginal.text = book.originalTitle
        binding.txtRelease.text = book.releaseDate
        binding.txtPages.text = book.pages.toString()
        binding.txtDesc.text = book.description

        Glide.with(this)
            .load(book.cover)
            .into(binding.imgCover)
    }
}
