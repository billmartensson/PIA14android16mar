package se.magictechnology.pia14android16mar

import androidx.lifecycle.ViewModel
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {

    lateinit var db : AppDatabase

    private var _todoitems = MutableStateFlow(listOf<Todoitem>())
    val todoitems: StateFlow<List<Todoitem>> = _todoitems.asStateFlow()


    fun loadtodo() {

        _todoitems.value = listOf()

        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            val todos = tododao.getAllTodo()

            _todoitems.value = todos
        }
    }

    fun loaddone() {
        _todoitems.value = listOf()
        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            val todos = tododao.getDone()

            _todoitems.value = todos
        }
    }

    fun loadnotdone() {
        _todoitems.value = listOf()
        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            val todos = tododao.getNotDone()

            _todoitems.value = todos
        }
    }

    fun addtodo(todo : Todoitem) {
        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            tododao.addTodo(todo)
            loadtodo()
        }
    }

    fun deletetodo(todo : Todoitem) {
        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            tododao.deleteTodo(todo)
            loadtodo()
        }
    }

    fun changedone(todo : Todoitem) {

        todo.done = !todo.done

        CoroutineScope(Dispatchers.IO).launch {
            val tododao = db.todoitemdao()
            tododao.updateTodo(todo)
            loadtodo()
        }
    }
}