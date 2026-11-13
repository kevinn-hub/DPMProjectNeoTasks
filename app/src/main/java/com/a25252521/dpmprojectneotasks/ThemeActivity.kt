package com.a25252521.dpmprojectneotasks

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.ImageView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowInsetsCompat

class ThemeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_theme)
        val mainLayout = findViewById<ConstraintLayout>(R.id.main)

        val color1 = findViewById<ImageView>(R.id.color1)
        val color2 = findViewById<ImageView>(R.id.color2)
        val color3 = findViewById<ImageView>(R.id.color3)
        val color4 = findViewById<ImageView>(R.id.color4)
        val color5 = findViewById<ImageView>(R.id.color5)
        val color6 = findViewById<ImageView>(R.id.color6)
        val color7 = findViewById<ImageView>(R.id.color7)
        val color8 = findViewById<ImageView>(R.id.color8)

        color1.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.primaryColor))
            Toast.makeText(this, "Tema Biru", Toast.LENGTH_SHORT).show()
        }

        color2.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.red))
            Toast.makeText(this, "Tema Merah", Toast.LENGTH_SHORT).show()
        }

        color3.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.green))
            Toast.makeText(this, "Tema Hijau", Toast.LENGTH_SHORT).show()
        }

        color4.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.orange))
            Toast.makeText(this, "Tema Oranye", Toast.LENGTH_SHORT).show()
        }

        color5.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.purple))
            Toast.makeText(this, "Tema Ungu", Toast.LENGTH_SHORT).show()
        }

        color6.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.yellow))
            Toast.makeText(this, "Tema Kuning", Toast.LENGTH_SHORT).show()
        }

        color7.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.teal))
            Toast.makeText(this, "Tema Teal", Toast.LENGTH_SHORT).show()
        }

        color8.setOnClickListener {
            mainLayout.setBackgroundColor(getColor(R.color.black))
            Toast.makeText(this, "Tema Hitam", Toast.LENGTH_SHORT).show()
        }

        val btnBack = findViewById<ImageView>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}