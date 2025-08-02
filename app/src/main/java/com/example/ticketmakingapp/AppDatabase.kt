package com.example.ticketmakingapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities= [TicketItem::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ticketItemDao(): TicketItemDao
    companion object {
        private var instance: AppDatabase? =null

        @Synchronized
        fun getDatbase (ctx: Context): AppDatabase {
            if (instance==null)
                instance = Room.databaseBuilder(ctx, AppDatabase::class.java, "database_v3")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build()

            return instance!!



        }
    }
}