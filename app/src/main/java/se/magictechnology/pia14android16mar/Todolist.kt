package se.magictechnology.pia14android16mar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun Todolist(todovm : TodoViewModel = viewModel()) {

    val todos = todovm.todoitems.collectAsState()

    LaunchedEffect(true) {
        todovm.loadtodo()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row {
            Button(onClick = {
                todovm.loadtodo()
            }) {
                Text("LOAD ALL")
            }

            Button(onClick = {
                todovm.loaddone()
            }) {
                Text("LOAD DONE")
            }

            Button(onClick = {
                todovm.loadnotdone()
            }) {
                Text("LOAD NOT DONE")
            }
        }
        Button(onClick = {
            val testtodo = Todoitem(0, "Do stuff", false)
            todovm.addtodo(testtodo)
        }) {
            Text("ADD")
        }

        LazyColumn() {
            items(todos.value.size) {
                Row(modifier = Modifier
                    .height(60.dp)
                    .fillMaxWidth()
                    .clickable {
                        //todovm.deletetodo(todos.value[it])
                        todovm.changedone(todos.value[it])
                    }
                ) {
                    Text(todos.value[it].todotitle)

                    if(todos.value[it].done) {
                        Text("DONE")
                    } else {
                        Text("NOT DONE")
                    }
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun TodolistPreview() {
    Todolist()
}