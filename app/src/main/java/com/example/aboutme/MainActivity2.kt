package com.example.aboutme

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.jar.Attributes

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvYear = findViewById<TextView>(R.id.tvYear)


        val tvName = intent.getStringExtra("name")
        val tvAge = intent.getIntExtra("age", 0)

        val birthYear = 2026 - tvAge

        tvWelcome.text = "Hello $tvName! You are $tvAge years old"
        tvYear.text = "Year of birth: $tvYear"

    }
}