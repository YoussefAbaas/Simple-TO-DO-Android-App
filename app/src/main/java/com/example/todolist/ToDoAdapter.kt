package com.example.todolist

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ToDoAdapter(private val todos: MutableList<ToDoItem>): RecyclerView.Adapter<ToDoAdapter.ToDOViewHolder>() {
    class ToDOViewHolder(itemView: View): RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ToDOViewHolder {
return ToDOViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_todo,parent,false))
    }

    private fun toggleStrikeThrough(title: TextView,isChecked: Boolean){
        if(isChecked)
        {
            title.paintFlags=title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        }
        else {
            title.paintFlags = title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

    }

    fun addToDO(todo: ToDoItem){
        todos.add(todo)
        notifyItemInserted(todos.size-1)
    }

    fun deleteDoneTODOs(){
        todos.removeAll{
            todo ->
            todo.isChecked
        }
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(
        holder: ToDOViewHolder,
        position: Int
    ) {
        val toDoItem=todos[position]
        holder.itemView.apply {
          val title=findViewById<TextView>(R.id.toDoTitle)
            title.text=toDoItem.title
            val cbDone=findViewById<CheckBox>(R.id.checkBox)
            cbDone.isChecked=toDoItem.isChecked
            toggleStrikeThrough(title,toDoItem.isChecked)
            cbDone.setOnCheckedChangeListener { _, isChecked ->
                toggleStrikeThrough(title,isChecked)
                toDoItem.isChecked=!toDoItem.isChecked
            }

        }
    }

    override fun getItemCount(): Int {
        return todos.size
    }

}