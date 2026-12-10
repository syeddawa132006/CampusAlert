package com.example.collegealert

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddTimeTableActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_timetable)

        val spinnerDay = findViewById<Spinner>(R.id.spinnerDay)
        val days = arrayOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        spinnerDay.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, days)

        val etSubject = findViewById<EditText>(R.id.etSubject)
        val etRoom = findViewById<EditText>(R.id.etRoom)
        val etTime = findViewById<EditText>(R.id.etTime)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val subject = etSubject.text.toString()
            val room = etRoom.text.toString()
            val time = etTime.text.toString()

            if (subject.isBlank() || time.isBlank()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val entry = TimeTableEntry(
                day = spinnerDay.selectedItem.toString(),
                subject = subject,
                room = room,
                time = time
            )
            TimeTableStorage.save(applicationContext, entry)
            finish()
        }
    }
}