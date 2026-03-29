package com.example.noty.roomdb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("noty_table")
data class Noty(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val title : String,
    val description : String,
    val date : String,
    val time : String,
    val color : String,
)
