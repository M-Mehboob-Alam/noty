package com.example.noty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.noty.repository.NotyRepository
import com.example.noty.roomdb.Noty
import com.example.noty.roomdb.NotyDb
import com.example.noty.screens.NewNotyAlertDialogue
import com.example.noty.screens.NotyList
import com.example.noty.ui.theme.NotyTheme
import com.example.noty.viewmodel.NotyViewModel
import com.example.noty.viewmodel.NotyViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val noty = Noty(
            title = "title",
            description = "description",
            date = "date",
            time = "time",
            color = "color"
        )

//        room db
        val database = NotyDb.getInstance(applicationContext)
//        repository
        val repository = NotyRepository(database.notyDao)
//        ViewModel Factory
        val viewModelFactory = NotyViewModelFactory(repository)
//        ViewModel
        val notyViewModel = ViewModelProvider(
            this,
            viewModelFactory
        )[NotyViewModel::class.java]
//        notyViewModel.insert(noty)
        setContent {
            NotyTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FAB(viewModel = notyViewModel)
                    }
                    )
                { innerPadding ->
                    //                    display  all notes
                    val notes by notyViewModel
                        .allNotes.observeAsState(emptyList())
                    NotyList(modifier = Modifier.padding(innerPadding), notes)
                }
            }
        }
    }
}

@Composable
fun FAB(viewModel: NotyViewModel){
    var showDialogue by remember {
        mutableStateOf(false)
    }
    FloatingActionButton(onClick = {

    }) {
        NewNotyAlertDialogue(viewModel,showDialogue = showDialogue, onDismiss = {
            showDialogue = false
        })
        IconButton(onClick = {
            showDialogue = true
        }) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Floating  Add Action  Button"
            )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NotyTheme {
        Greeting("Android")
    }
}