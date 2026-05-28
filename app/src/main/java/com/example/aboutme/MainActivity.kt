package com.example.aboutme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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
        val tvName = findViewById<TextView>(R.id.tvName)
        val etName = findViewById<EditText>(R.id.etName)
        val tvAge = findViewById<TextView>(R.id.tvAge)
        val etAge = findViewById<EditText>(R.id.etAge)
        val button = findViewById<Button>(R.id.button)
        val tvResults = findViewById<TextView>(R.id.tvResults)

        button.setOnClickListener {
            val tvName = etName.text.toString()
            val tvAge = etAge.text.toString()

            var Screen = Intent(this, MainActivity2::class.java)
            Screen.putExtra("name", tvName)
            Screen.putExtra("age", tvAge)
            startActivity(Screen)
        }

    }
}