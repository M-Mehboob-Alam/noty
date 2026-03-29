package com.example.noty.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.noty.roomdb.Noty

@Composable
fun NotyListItem(noty : Noty){
    Card {
        Column(
            verticalArrangement = Arrangement.Center
        ) {
            Text("${noty.id}")
            Text("${noty.title}")
            Text("${noty.description}")
            Text("${noty.date}")
            Text("${noty.time}")
        }
    }
}