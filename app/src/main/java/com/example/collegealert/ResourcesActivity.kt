package com.example.collegealert

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ResourcesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resources)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<android.widget.Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddResourceActivity::class.java))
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

        val list = ResourceStorage.getAll(applicationContext)
        if (list.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            val uiItems = list.map {
                ListItemUi(
                    title = it.title,
                    subtitle = it.description,
                    tag = if (it.link.isNotBlank()) "Link" else "Note",
                    tagColorRes = if (it.link.isNotBlank()) R.color.tag_purple else R.color.text_grey
                )
            }
            recyclerView.adapter = SimpleListAdapter(
                uiItems,
                onClick = { pos ->
                    val link = list[pos].link
                    if (link.isNotBlank()) {
                        try {
                            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link)))
                        } catch (e: Exception) {
                            android.widget.Toast.makeText(this, "Invalid link", android.widget.Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                onLongClick = { pos ->
                    AlertDialog.Builder(this)
                        .setTitle("Delete Resource")
                        .setMessage("Delete \"${list[pos].title}\"?")
                        .setPositiveButton("Delete") { _, _ ->
                            ResourceStorage.delete(applicationContext, list[pos])
                            loadData()
                        }
                        .setNegativeButton("Cancel", null)
                        .show()
                }
            )
        }
    }
}