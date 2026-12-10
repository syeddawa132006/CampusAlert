package com.example.collegealert

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AddEventActivity : AppCompatActivity() {

    private var selectedTime: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_event)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etLocation = findViewById<EditText>(R.id.etLocation)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)

        val categories = arrayOf("General", "Exam", "Seminar", "Deadline", "Sports", "Workshop")
        spinnerCategory.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        findViewById<Button>(R.id.btnPickDate).setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, y, m, d ->
                TimePickerDialog(this, { _, h, min ->
                    cal.set(y, m, d, h, min)
                    selectedTime = cal.timeInMillis
                    Toast.makeText(this, "Date & time set", Toast.LENGTH_SHORT).show()
                }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show()
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val title = etTitle.text.toString()
            val location = etLocation.text.toString()
            val category = spinnerCategory.selectedItem.toString()

            if (title.isBlank() || selectedTime == 0L) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val event = Event(title = title, location = location, dateTime = selectedTime, category = category)
            EventStorage.saveEvent(applicationContext, event)
            finish()
        }
    }
}