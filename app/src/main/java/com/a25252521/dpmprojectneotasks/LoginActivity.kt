package com.a25252521.dpmprojectneotasks

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val emailLogin = findViewById<EditText>(R.id.emailLogin)
        val passLogin = findViewById<EditText>(R.id.passLogin)

        btnLogin.setOnClickListener {
            val inputEmail = emailLogin.text.toString().trim()
            val inputPass = passLogin.text.toString().trim()

            // Ambil data yang tersimpan di SharedPreferences
            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            val savedEmail = sharedPref.getString("saved_email", "")
            val savedPass = sharedPref.getString("saved_password", "")

            // Cocokkan input user dengan data yang tersimpan
            if (inputEmail == savedEmail && inputPass == savedPass) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                // Pindah ke Dashboard / MainActivity
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Email atau password yang anda masukan salah", Toast.LENGTH_SHORT).show()
                emailLogin.setBackgroundResource(R.drawable.alert_edit_text)
                passLogin.setBackgroundResource(R.drawable.alert_edit_text)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}