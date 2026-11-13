package com.a25252521.dpmprojectneotasks

import android.content.Intent
import android.widget.TextView
import android.widget.Toast
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProjectActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_project)

        val tvProject = findViewById<TextView>(R.id.textView8)
        val tvDeadline = findViewById<TextView>(R.id.textView41)
        val tvTask = findViewById<TextView>(R.id.textView39)

        val shared = getSharedPreferences("ProjectData", MODE_PRIVATE)

        val task = shared.getString("task", "")
        val project = shared.getString("project", "")
        val deadline = shared.getString("deadline", "")

        tvTask.text = task
        tvProject.text = project
        tvDeadline.text = deadline

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val MnStarred = findViewById<TextView>(R.id.MnStarred)
        val MenuMyTasks = findViewById<TextView>(R.id.MenuMyTasks)
        val BtnProject = findViewById<Button>(R.id.BtnProject)

        MnStarred.setOnClickListener {
            Toast.makeText(this, "Membuka Starred", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, StarredActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        MenuMyTasks.setOnClickListener {
            Toast.makeText(this, "Kembali ke My Tasks", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        BtnProject.setOnClickListener {
            Toast.makeText(this, "Project", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, EditTaskActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}