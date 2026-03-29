package com.example.noty.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.noty.roomdb.Noty

@Composable
fun NotyList(modifier: Modifier,notes: List<Noty>){
    LazyColumn {
        notes.forEach {
            item {
                NotyListItem(noty = it)
            }
        }
    }
}