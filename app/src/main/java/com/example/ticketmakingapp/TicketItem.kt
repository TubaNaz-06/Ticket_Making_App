package com.example.ticketmakingapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
class TicketItem(

@PrimaryKey(autoGenerate = true)
var id: Int,
var Recipientname: String,
var Price: Int,
var Destinationcity: String,
var Departurecity: String,
var Bookingdate: String,
var Bookingtime: String,
var Seatnumber:String


)
{
    constructor() : this(0, "", 0, "", "", "", "","")
}