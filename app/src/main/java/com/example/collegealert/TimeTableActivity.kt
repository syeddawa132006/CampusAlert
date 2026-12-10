package com.example.collegealert

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TimeTableActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timetable)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<android.widget.Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddTimeTableActivity::class.java))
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

        val list = TimeTableStorage.getAll(applicationContext)
        if (list.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            val uiItems = list.map {
                ListItemUi(
                    title = "${it.subject} (${it.day})",
                    subtitle = "${it.room} • ${it.time}",
                    tag = it.day.take(3),
                    tagColorRes = R.color.tag_teal
                )
            }
            recyclerView.adapter = SimpleListAdapter(uiItems, onLongClick = { pos ->
                AlertDialog.Builder(this)
                    .setTitle("Delete Class")
                    .setMessage("Delete \"${list[pos].subject}\"?")
                    .setPositiveButton("Delete") { _, _ ->
                        TimeTableStorage.delete(applicationContext, list[pos])
                        loadData()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            })
        }
    }
}