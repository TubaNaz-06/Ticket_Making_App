package com.example.ticketmakingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ticketmakingapp.databinding.ActivityMainBinding
import com.example.ticketmakingapp.databinding.ActivityMainBinding.*
import com.example.ticketmakingapp.databinding.AddTicketItemActivityBinding

class MainActivity : AppCompatActivity() {

   lateinit var  binding :ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.floatingActionButton.setOnClickListener {
           startActivity ( Intent(this, AddTicketItemActivity::class.java))

        }

       binding.floatingActionButton2.setOnClickListener {
           startActivity(Intent(this,ViewTicketItemActivity::class.java))
       }





    }
}