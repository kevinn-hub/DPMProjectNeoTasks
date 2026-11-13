package com.a25252521.dpmprojectneotasks

import android.annotation.SuppressLint
import android.content.Intent
import android.widget.Toast
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val MnStarred = findViewById<TextView>(R.id.MnStarred)
        val BtnNewTasks = findViewById<Button>(R.id.BtnProject)
        val MnProject = findViewById<TextView>(R.id.MnProject)
        val MnSort = findViewById<ImageView>(R.id.MnSort)
        val MnKebab = findViewById<ImageView>(R.id.MnKebab)
        val MnNewList = findViewById<TextView>(R.id.MnNewList)
        val Profil = findViewById<ImageView>(R.id.Profil)

        Profil.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        MnStarred.setOnClickListener {
            startActivity(Intent(this, StarredActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        BtnNewTasks.setOnClickListener {
            startActivity(Intent(this, NewTaskActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        MnProject.setOnClickListener {
            Toast.makeText(this, "Membuka Project", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, ProjectActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        MnNewList.setOnClickListener {
            Toast.makeText(this, "Membuka NewList", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, NewListActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        MnSort.setOnClickListener {
            Toast.makeText(this, "Membuka menu Sort By", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, SortByActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        MnKebab.setOnClickListener {
            Toast.makeText(this, "Membuka menu Kebab", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, KebabMenuActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}