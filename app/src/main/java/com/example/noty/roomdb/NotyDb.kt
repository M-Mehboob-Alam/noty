package com.example.noty.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Noty::class], version = 1)
abstract class NotyDb : RoomDatabase() {
    abstract val notyDao: NotyDao

    //    singleton
    companion object {
        @Volatile
        private var INSTANCE: NotyDb? = null
        fun getInstance(context: Context): NotyDb {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {

                    //    creating database object
                     instance = Room.databaseBuilder(
                        context,
                        NotyDb::class.java,
                        "noty_db"
                    ).build()
                }
                INSTANCE = instance
                return instance

            }
        }
    }
}