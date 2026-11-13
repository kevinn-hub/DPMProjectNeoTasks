package com.a25252521.dpmprojectneotasks

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class EditTaskActivity : AppCompatActivity() {

    private lateinit var etTask: EditText
    private lateinit var etProject: EditText
    private lateinit var etDeadline: EditText

    private lateinit var btnTambahProject: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_taks)


        etTask = findViewById(R.id.etTask)
        etProject = findViewById(R.id.etProject)
        etDeadline = findViewById(R.id.etDeadline)

        btnTambahProject = findViewById(R.id.btnTambahProject)


        btnTambahProject.setOnClickListener {

            val task = etTask.text.toString()
            val project = etProject.text.toString()
            val deadline = etDeadline.text.toString()


            if(task.isEmpty() || project.isEmpty() || deadline.isEmpty()) {

                Toast.makeText(
                    this,
                    "Data belum lengkap",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val shared = getSharedPreferences(
                    "ProjectData",
                    MODE_PRIVATE
                )

                shared.edit()
                    .putString("task", task)
                    .putString("project", project)
                    .putString("deadline", deadline)
                    .apply()


                Toast.makeText(
                    this,
                    "Project berhasil ditambahkan",
                    Toast.LENGTH_SHORT
                ).show()


                val intent = Intent(
                    this,
                    ProjectActivity::class.java
                )

                startActivity(intent)

                finish()
            }
        }
    }
}