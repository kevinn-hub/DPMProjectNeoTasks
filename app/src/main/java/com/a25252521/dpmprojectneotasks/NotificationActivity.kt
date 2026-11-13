package com.a25252521.dpmprojectneotasks

import android.os.Bundle
import android.widget.ImageView
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class NotificationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_notification)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageView>(R.id.imageView4)
        val switchNotification = findViewById<Switch>(R.id.switchNotification)

        // Tombol kembali
        btnBack.setOnClickListener {
            finish()
        }

        // Switch Notification
        switchNotification.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                Toast.makeText(this, "Notifikasi Aktif", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Notifikasi Nonaktif", Toast.LENGTH_SHORT).show()
            }

        }
    }
}