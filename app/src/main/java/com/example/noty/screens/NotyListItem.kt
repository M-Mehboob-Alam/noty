package com.example.noty.screens

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.example.noty.roomdb.Noty

@Composable
fun NotyListItem(noty : Noty){
    val bgColor = try {
        Color(AndroidColor.parseColor(noty.color))
    }catch (e:  Exception){
        Color.White
    }
    Card(
//        modifier = Modifier.background(bgColor)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().background(bgColor),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Text(

               text =  "${noty.id}",
                fontSize = 8.sp,

            )
            Text("${noty.title}")
            Text("${noty.description}")
            Text("${noty.date}")
            Text("${noty.time}")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun NotyListItemPreview(){
    NotyListItem(Noty(1,"title","description","date","time", "#f89388"))

}