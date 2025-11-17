package com.example.prac3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val browseButton = findViewById<Button>(R.id.button_login)
        val inputurl = findViewById<EditText>(R.id.text_view_email_id)
        browseButton.setOnClickListener {
            Toast.makeText(this, "Browse button is clicked", Toast.LENGTH_SHORT).show()
        }
    }
    private fun intentfun(){
        findViewById<Button>(R.id.button_login)
    }
}