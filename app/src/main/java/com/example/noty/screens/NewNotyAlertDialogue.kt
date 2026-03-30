package com.example.noty.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.noty.roomdb.Noty
import com.example.noty.viewmodel.NotyViewModel

@Composable
fun NewNotyAlertDialogue(viewModel: NotyViewModel, showDialogue: Boolean, onDismiss: () -> Unit) {
    var title by remember {
        mutableStateOf("")
    }
    var description by remember {
        mutableStateOf("")
    }
    var date by remember {
        mutableStateOf("")
    }
    var time by remember {
        mutableStateOf("")
    }
    var color by remember {
        mutableStateOf("")
    }
    if (showDialogue) {
        AlertDialog(
            onDismissRequest = {
                onDismiss()
            },
            title = {
                Text("Create a new Note")
            },


            dismissButton = {
                Button(onClick = {
                    onDismiss()
                }) {
                    Text("Cancel")
                }
            },

            text = {
                Column {
                    TextField(
                        value = title,
                        onValueChange = { title = it },
                        label = {
                            Text("Enter Title")
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TextField(
                        value = description,
                        onValueChange = { description = it },
                        label = {
                            Text("Enter Description")
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TextField(
                        value = date,
                        onValueChange = { date = it },
                        label = {
                            Text("Enter Date")
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TextField(
                        value = time,
                        onValueChange = { time = it },
                        label = {
                            Text("Enter Time")
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TextField(
                        value = color,
                        onValueChange = { color = it },
                        label = {
                            Text("Enter Color")
                        }
                    )

                }
            },
            confirmButton = {
                val createNoty = Noty(
                    title = title,
                    description = description,
                    date = date,
                    time = time,
                    color = color
                )
                Button(onClick = {
                    viewModel.insert(createNoty)
                    title = ""
                    description = ""
                    date = ""
                    time = ""
                    color = ""
                    onDismiss()
                }) {
                    Text("Create")
                }
            },

            )
    }

}