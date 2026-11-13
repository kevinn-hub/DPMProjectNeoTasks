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

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val userSign = findViewById<EditText>(R.id.etTask)
        val emailSign =  findViewById<EditText>(R.id.etProject)
        val signPass = findViewById<EditText>(R.id.etDeadline)
        val signConfirmSign = findViewById<EditText>(R.id.etKonfirmasiDeadline)

        btnSignUp.setOnClickListener {
            val user = userSign.text.toString().trim()
            val email = emailSign.text.toString().trim()
            val pass = signPass.text.toString().trim()
            val confirmPass = signConfirmSign.text.toString().trim()

            // 1. Validasi: Cek masing-masing kolom secara individual
            var isValid = true

            if (user.isEmpty()) {
                userSign.setBackgroundResource(R.drawable.alert_edit_text)
                isValid = false
            } else {
                userSign.setBackgroundResource(R.drawable.default_edit_text) // Kembalikan ke normal jika terisi
            }

            if (email.isEmpty()) {
                emailSign.setBackgroundResource(R.drawable.alert_edit_text)
                isValid = false
            } else {
                emailSign.setBackgroundResource(R.drawable.default_edit_text)
            }

            if (pass.isEmpty()) {
                signPass.setBackgroundResource(R.drawable.alert_edit_text)
                isValid = false
            } else {
                signPass.setBackgroundResource(R.drawable.default_edit_text)
            }

            if (confirmPass.isEmpty()) {
                signConfirmSign.setBackgroundResource(R.drawable.alert_edit_text)
                isValid = false
            } else {
                signConfirmSign.setBackgroundResource(R.drawable.default_edit_text)
            }

            // Jika ada salah satu yang kosong, hentikan proses
            if (!isValid) {
                Toast.makeText(this, "Silakan lengkapi kolom yang ditandai!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. Validasi: Pastikan password dan konfirmasi password sama
            if (pass != confirmPass) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                signPass.setBackgroundResource(R.drawable.alert_edit_text)
                signConfirmSign.setBackgroundResource(R.drawable.alert_edit_text)
                return@setOnClickListener
            } else {
                // Pastikan background kembali normal jika ternyata sudah cocok setelah diperbaiki
                signPass.setBackgroundResource(R.drawable.default_edit_text)
                signConfirmSign.setBackgroundResource(R.drawable.default_edit_text)
            }

            // 3. PROSES MENYIMPAN DATA (Menggunakan SharedPreferences)
            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putString("saved_username", user)
            editor.putString("saved_email", email)
            editor.putString("saved_password", pass)
            editor.apply() // Data sekarang tersimpan permanen di lokal HP

            Toast.makeText(this, "Akun berhasil dibuat!", Toast.LENGTH_SHORT).show()

            // 4. Pindah ke halaman Login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Menutup SignUpActivity agar user tidak bisa 'back' ke sini lagi
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
