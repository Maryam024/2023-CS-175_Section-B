package com.example.quiz1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        // Get all TextViews
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvAppointmentType = findViewById<TextView>(R.id.tvAppointmentType)
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val tvTime = findViewById<TextView>(R.id.tvTime)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Get data from intent
        tvName.text = "Name: ${intent.getStringExtra("fullName")}"
        tvPhone.text = "Phone: ${intent.getStringExtra("phone")}"
        tvEmail.text = "Email: ${intent.getStringExtra("email")}"
        tvAppointmentType.text = "Appointment Type: ${intent.getStringExtra("appointmentType")}"
        tvDate.text = "Date: ${intent.getStringExtra("date")}"
        tvTime.text = "Time: ${intent.getStringExtra("time")}"
        tvGender.text = "Gender: ${intent.getStringExtra("gender")}"

        btnBack.setOnClickListener {
            finish()
        }
    }
}