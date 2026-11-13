package com.a25252521.dpmprojectneotasks

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class StarredActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_starred)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val BtnNewTasks = findViewById<Button>(R.id.BtnProject)
        val MnMyTasks = findViewById<TextView>(R.id.MnMyTasks)

        BtnNewTasks.setOnClickListener {
            Toast.makeText(this, "Membuka New Task", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, NewTaskActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        MnMyTasks.setOnClickListener {
            Toast.makeText(this, "Membuka Home", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}