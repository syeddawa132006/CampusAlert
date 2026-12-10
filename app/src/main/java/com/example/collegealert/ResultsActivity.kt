package com.example.collegealert

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<android.widget.Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddResultActivity::class.java))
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

        val list = ResultStorage.getAll(applicationContext)
        if (list.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            val uiItems = list.map {
                val percentage = (it.marksObtained * 100) / it.totalMarks
                val grade = when {
                    percentage >= 85 -> "A+"
                    percentage >= 70 -> "A"
                    percentage >= 60 -> "B"
                    percentage >= 50 -> "C"
                    else -> "D"
                }
                val color = if (percentage >= 60) R.color.tag_teal else R.color.tag_orange
                ListItemUi(
                    title = it.subject,
                    subtitle = "${it.marksObtained}/${it.totalMarks} ($percentage%)",
                    tag = grade,
                    tagColorRes = color
                )
            }
            recyclerView.adapter = SimpleListAdapter(uiItems, onLongClick = { pos ->
                AlertDialog.Builder(this)
                    .setTitle("Delete Result")
                    .setMessage("Delete \"${list[pos].subject}\"?")
                    .setPositiveButton("Delete") { _, _ ->
                        ResultStorage.delete(applicationContext, list[pos])
                        loadData()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            })
        }
    }
}