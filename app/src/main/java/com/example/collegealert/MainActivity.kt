package com.example.collegealert

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setGreeting()
        setupClicks()
    }

    override fun onResume() {
        super.onResume()
        loadTopAlerts()
    }

    private fun setGreeting() {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val greeting = when {
            hour < 12 -> "Good Morning! 👋"
            hour < 17 -> "Good Afternoon! 👋"
            else -> "Good Evening! 👋"
        }
        findViewById<TextView>(R.id.tvGreeting).text = greeting
    }

    private fun loadTopAlerts() {
        val recyclerView = findViewById<RecyclerView>(R.id.rvAlerts)
        val tvNoAlerts = findViewById<TextView>(R.id.tvNoAlerts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val events = EventStorage.getAllEvents(applicationContext).take(3)

        if (events.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvNoAlerts.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            tvNoAlerts.visibility = View.GONE
            recyclerView.adapter = TopAlertsAdapter(events)
        }
    }

    private fun setupClicks() {
        findViewById<TextView>(R.id.tvSeeAll).setOnClickListener {
            startActivity(Intent(this, EventListActivity::class.java))
        }

        findViewById<CardView>(R.id.qaEvents).setOnClickListener {
            startActivity(Intent(this, EventListActivity::class.java))
        }

        findViewById<CardView>(R.id.qaAddEvent).setOnClickListener {
            startActivity(Intent(this, AddEventActivity::class.java))
        }

        findViewById<CardView>(R.id.qaTimeTable).setOnClickListener {
            startActivity(Intent(this, TimeTableActivity::class.java))
        }
        findViewById<CardView>(R.id.qaResults).setOnClickListener {
            startActivity(Intent(this, ResultsActivity::class.java))
        }
        findViewById<CardView>(R.id.qaAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentsActivity::class.java))
        }
        findViewById<CardView>(R.id.qaResources).setOnClickListener {
            startActivity(Intent(this, ResourcesActivity::class.java))
        }

        findViewById<android.widget.LinearLayout>(R.id.navHome).setOnClickListener { }

        findViewById<android.widget.LinearLayout>(R.id.navEvents).setOnClickListener {
            startActivity(Intent(this, EventListActivity::class.java))
        }

        findViewById<android.widget.LinearLayout>(R.id.navAdd).setOnClickListener {
            startActivity(Intent(this, AddEventActivity::class.java))
        }

        findViewById<android.widget.LinearLayout>(R.id.navAbout).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("About College Alert")
                .setMessage("College Alert helps students stay updated with campus events like exams, seminars, and deadlines.\n\nBuilt with ❤️ using Kotlin & Android.")
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun showComingSoon() {
        Toast.makeText(this, "Coming soon! 🚀", Toast.LENGTH_SHORT).show()
    }
}