package com.example.ticketmakingapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ticketmakingapp.databinding.AddTicketItemActivityBinding


class AddTicketItemActivity : AppCompatActivity() {
lateinit var  binding : AddTicketItemActivityBinding

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding = AddTicketItemActivityBinding.inflate(layoutInflater)
    setContentView(binding.root)
    binding.save.setOnClickListener {
        val ticketitem = TicketItem()

        ticketitem.Recipientname = binding.Recipientname.editText?.text.toString()
        ticketitem.Price = binding.Price.editText?.text.toString().toInt()
        ticketitem.Destinationcity = binding.Destinationcity.editText?.text.toString()
        ticketitem.Departurecity = binding.Departurecity.editText?.text.toString()
        ticketitem.Bookingdate = binding.Bookingdate.editText?.text.toString()
        ticketitem.Bookingtime = binding.Bookingtime.editText?.text.toString()
        ticketitem.Seatnumber = binding.Seatnumber.editText?.text.toString()

        val appDatabase=AppDatabase.getDatbase(this)
        appDatabase.ticketItemDao().save(ticketitem)

        Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
        finish()
    }
}
}