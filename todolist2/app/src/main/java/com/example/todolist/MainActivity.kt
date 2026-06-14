package com.example.todolist

import android.R
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemLongClickListener
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var taskInput: EditText? = null
    var addBtn: Button? = null
    var listView: ListView? = null

    var taskList: ArrayList<String?>? = null
    var adapter: ArrayAdapter<String?>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        taskInput = findViewById<EditText?>(R.id.taskInput)
        addBtn = findViewById<Button?>(R.id.addBtn)
        listView = findViewById<ListView?>(R.id.listView)

        taskList = ArrayList<String?>()

        adapter = ArrayAdapter<String?>(
            this,
            R.layout.simple_list_item_1,
            taskList
        )

        listView!!.setAdapter(adapter)

        // Add task
        addBtn!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val task = taskInput!!.getText().toString()

                if (!task.isEmpty()) {
                    taskList!!.add(task)
                    adapter!!.notifyDataSetChanged()
                    taskInput!!.setText("")
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Enter task first",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        })

        // Delete task on long press
        listView!!.setOnItemLongClickListener(OnItemLongClickListener { parent: AdapterView<*>?, view: View?, position: Int, id: Long ->
            taskList!!.removeAt(position)
            adapter!!.notifyDataSetChanged()
            Toast.makeText(
                this@MainActivity,
                "Task deleted",
                Toast.LENGTH_SHORT
            ).show()
            true
        })
    }
}