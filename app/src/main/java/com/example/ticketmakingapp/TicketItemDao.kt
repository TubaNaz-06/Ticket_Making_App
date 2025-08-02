package com.example.ticketmakingapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TicketItemDao {

    @Query("SELECT * FROM TicketItem")
    fun getAll(): List<TicketItem>

    @Insert
    fun save (item: TicketItem)

    @Delete
    fun delete (item: TicketItem)

}