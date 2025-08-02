package com.example.ticketmakingapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ticketmakingapp.databinding.ActivitySplashBinding
import com.example.ticketmakingapp.databinding.ViewTicketItemActivityBinding

class ViewTicketItemActivity : AppCompatActivity() {

    lateinit var binding: ViewTicketItemActivityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ViewTicketItemActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerview.layoutManager= LinearLayoutManager(this)
        val adapter: TicketRecyclerAdapter = TicketRecyclerAdapter(AppDatabase.getDatbase(this).ticketItemDao().getAll())
        binding.recyclerview.adapter=adapter
    }



}