package com.example.todolist

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var toDoAdapter: ToDoAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.rvToDoItems)
        val todoList = mutableListOf(
            ToDoItem("Learn Kotlin", false),
            ToDoItem("Build App", true)
        )

         toDoAdapter = ToDoAdapter(todoList)

        recyclerView.adapter = toDoAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val addBtn=findViewById<Button>(R.id.AddToDO)
        val deleteBtn=findViewById<Button>(R.id.DeleteToDO)
        val editText=findViewById<EditText>(R.id.editText)

        addBtn.setOnClickListener {
            val title=editText.text.toString()
            if(title.isNotEmpty()){
                val toDo= ToDoItem(title)
                toDoAdapter.addToDO(toDo)
                editText.text.clear()
            }
        }

        deleteBtn.setOnClickListener {
            toDoAdapter.deleteDoneTODOs()
        }

    }
}