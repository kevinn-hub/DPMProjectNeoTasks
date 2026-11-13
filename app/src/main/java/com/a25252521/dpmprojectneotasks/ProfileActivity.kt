package com.a25252521.dpmprojectneotasks

import android.content.Intent
import android.widget.ImageView
import android.widget.Toast
import android.widget.TextView
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnAccountSync = findViewById<TextView>(R.id.btnAccountSync)
        val btnNotification = findViewById<TextView>(R.id.btnNotification)
        val btnTheme = findViewById<TextView>(R.id.btnTheme)
        val btnAbout = findViewById<TextView>(R.id.btnAbout)

        // Kembali ke halaman sebelumnya
        btnBack.setOnClickListener {
            finish()
        }

        // Account Sync
        btnAccountSync.setOnClickListener {
            Toast.makeText(this, "Membuka Account Sync", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SyncActivity::class.java))
        }

        // Notification
        btnNotification.setOnClickListener {
            Toast.makeText(this, "Membuka Notifikasi", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        // Theme
        btnTheme.setOnClickListener {
            Toast.makeText(this, "Membuka Tema", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ThemeActivity::class.java))
        }

        // About
        btnAbout.setOnClickListener {
            Toast.makeText(this, "Membuka About", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, AboutActivity::class.java))
        }

    }
}