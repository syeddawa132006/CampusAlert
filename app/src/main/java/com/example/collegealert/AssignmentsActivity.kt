package com.example.collegealert

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AssignmentsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignments)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<android.widget.Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddAssignmentActivity::class.java))
        }
        loadData()
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val list = AssignmentStorage.getAll(applicationContext)
        if (list.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val uiItems = list.map {
                ListItemUi(
                    title = it.title,
                    subtitle = "${it.subject} • Due: ${sdf.format(Date(it.dueDate))}",
                    tag = if (it.isDone) "Done" else "Pending",
                    tagColorRes = if (it.isDone) R.color.tag_teal else R.color.tag_orange
                )
            }
            recyclerView.adapter = SimpleListAdapter(
                uiItems,
                onClick = { pos ->
                    AssignmentStorage.toggleDone(applicationContext, list[pos])
                    loadData()
                },
                onLongClick = { pos ->
                    AlertDialog.Builder(this)
                        .setTitle("Delete Assignment")
                        .setMessage("Delete \"${list[pos].title}\"?")
                        .setPositiveButton("Delete") { _, _ ->
                            AssignmentStorage.delete(applicationContext, list[pos])
                            loadData()
                        }
                        .setNegativeButton("Cancel", null)
                        .show()
                }
            )
        }
    }
}