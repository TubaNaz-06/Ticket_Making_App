package com.example.ticketmakingapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ticketmakingapp.databinding.ItemTicketBinding
import java.util.zip.Inflater

class TicketRecyclerAdapter(val items: List<TicketItem>) :
    RecyclerView.Adapter<TicketItemViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TicketItemViewHolder {
        return TicketItemViewHolder(ItemTicketBinding.inflate(LayoutInflater.from(parent.context),parent, false))
    }

    override fun getItemCount(): Int {
       return  items.size
    }

    override fun onBindViewHolder(holder: TicketItemViewHolder, position: Int) {
        val item = items.get(position)
       holder.binding.name.text=item.Recipientname
        holder.binding.fair.text=item.Price.toString()
        holder.binding.Departure.text=item.Departurecity
        holder.binding.Destination.text=item.Destinationcity
        holder.binding.number.text=item.Seatnumber

    }
}