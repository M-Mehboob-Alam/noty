package com.example.noty.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noty.roomdb.Noty

@Composable
fun NotyList(modifier: Modifier,notes: List<Noty>){
    LazyVerticalStaggeredGrid(StaggeredGridCells.Fixed(2),
        modifier = Modifier.padding(10.dp),
        contentPadding = PaddingValues(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalItemSpacing = 10.dp,

        ) {
        notes.forEach {
            item {
                NotyListItem(noty = it)
            }
        }
    }
//    LazyColumn {
//        notes.forEach {
//            item {
//                NotyListItem(noty = it)
//            }
//        }
//    }
}

