package com.example.quiz1

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class BookAppointmentActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var spinnerAppointmentType: Spinner
    private lateinit var tvDate: TextView
    private lateinit var tvTime: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var cbTerms: CheckBox
    private lateinit var btnConfirm: Button

    private var selectedDate = ""
    private var selectedTime = ""
    private var selectedGender = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        // Initialize views
        initViews()

        // Setup Spinner
        setupSpinner()

        // Setup Date Picker
        setupDatePicker()

        // Setup Time Picker
        setupTimePicker()

        // Setup Confirm Button
        btnConfirm.setOnClickListener {
            if (validateForm()) {
                navigateToConfirmation()
            }
        }
    }

    private fun initViews() {
        etFullName = findViewById(R.id.etFullName)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        spinnerAppointmentType = findViewById(R.id.spinnerAppointmentType)
        tvDate = findViewById(R.id.tvDate)
        tvTime = findViewById(R.id.tvTime)
        radioGroup = findViewById(R.id.radioGroup)
        cbTerms = findViewById(R.id.cbTerms)
        btnConfirm = findViewById(R.id.btnConfirm)

        // Set default text
        tvDate.text = "Select Date"
        tvTime.text = "Select Time"

        // Get selected gender
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbMale -> selectedGender = "Male"
                R.id.rbFemale -> selectedGender = "Female"
                R.id.rbOther -> selectedGender = "Other"
            }
        }
    }

    private fun setupSpinner() {
        val appointmentTypes = arrayOf(
            "Select Type",
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, appointmentTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAppointmentType.adapter = adapter
    }

    private fun setupDatePicker() {
        tvDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    tvDate.text = selectedDate
                },
                year, month, day
            )
            datePickerDialog.show()
        }
    }

    private fun setupTimePicker() {
        tvTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePickerDialog = TimePickerDialog(
                this,
                { _, selectedHour, selectedMinute ->
                    selectedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
                    tvTime.text = selectedTime
                },
                hour, minute, true
            )
            timePickerDialog.show()
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        // Validate Name
        if (etFullName.text.toString().trim().isEmpty()) {
            etFullName.error = "Name is required"
            isValid = false
        }

        // Validate Phone
        if (etPhone.text.toString().trim().isEmpty()) {
            etPhone.error = "Phone number is required"
            isValid = false
        }

        // Validate Email
        if (etEmail.text.toString().trim().isEmpty()) {
            etEmail.error = "Email is required"
            isValid = false
        }

        // Validate Appointment Type
        if (spinnerAppointmentType.selectedItemPosition == 0) {
            Toast.makeText(this, "Please select appointment type", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Date
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select date", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Time
        if (selectedTime.isEmpty()) {
            Toast.makeText(this, "Please select time", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Gender
        if (radioGroup.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Validate Terms
        if (!cbTerms.isChecked) {
            Toast.makeText(this, "Please accept terms and conditions", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        return isValid
    }

    private fun navigateToConfirmation() {
        val intent = Intent(this, ConfirmationActivity::class.java)
        intent.putExtra("fullName", etFullName.text.toString())
        intent.putExtra("phone", etPhone.text.toString())
        intent.putExtra("email", etEmail.text.toString())
        intent.putExtra("appointmentType", spinnerAppointmentType.selectedItem.toString())
        intent.putExtra("date", selectedDate)
        intent.putExtra("time", selectedTime)
        intent.putExtra("gender", selectedGender)
        startActivity(intent)
    }
}