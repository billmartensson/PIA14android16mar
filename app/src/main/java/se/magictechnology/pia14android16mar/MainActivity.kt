package se.magictechnology.pia14android16mar

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import se.magictechnology.pia14android16mar.ui.theme.PIA14android16marTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "database-name"
        ).build()

        val todovm = TodoViewModel()
        todovm.db = db

        //testtodo(db)



        setContent {
            PIA14android16marTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Todolist(todovm)
                    }
                }
            }
        }
    }


    fun testtodo(db : AppDatabase) {
        Log.i("PIA14DEBUG", "TESTTODO")

        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            val todos = tododao.getAllTodo()

            todos.forEach {
                Log.i("PIA14DEBUG", it.todotitle)
            }

            var todo = Todoitem(0, "Buy water", false)
            tododao.addTodo(todo)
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
    PIA14android16marTheme {
        Greeting("Android")
    }
}