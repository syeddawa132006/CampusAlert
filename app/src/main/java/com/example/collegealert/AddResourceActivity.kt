package com.example.collegealert

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddResourceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_resource)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val etLink = findViewById<EditText>(R.id.etLink)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val title = etTitle.text.toString()
            val desc = etDescription.text.toString()
            val link = etLink.text.toString()

            if (title.isBlank()) {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            ResourceStorage.save(applicationContext, Resource(title = title, description = desc, link = link))
            finish()
        }
    }
}