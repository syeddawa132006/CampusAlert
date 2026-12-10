package com.example.collegealert

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_result)

        val etSubject = findViewById<EditText>(R.id.etSubject)
        val etMarks = findViewById<EditText>(R.id.etMarks)
        val etTotal = findViewById<EditText>(R.id.etTotal)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val subject = etSubject.text.toString()
            val marks = etMarks.text.toString().toIntOrNull()
            val total = etTotal.text.toString().toIntOrNull()

            if (subject.isBlank() || marks == null || total == null || total == 0) {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            ResultStorage.save(applicationContext, Result(subject = subject, marksObtained = marks, totalMarks = total))
            finish()
        }
    }
}