package com.example.fitnesstrackerrrr

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddDataActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageView
    private lateinit var tvInputTitle: TextView
    private lateinit var edtInputValue: EditText
    private lateinit var btnSave: Button

    private lateinit var cardWeight: LinearLayout
    private lateinit var cardHeight: LinearLayout
    private lateinit var cardBP: LinearLayout
    private lateinit var cardHeart: LinearLayout
    private lateinit var cardOxygen: LinearLayout

    private var selectedCategory = "Weight"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fitnessdatapage)

        // 🔹 Initialize Views
        btnBack = findViewById(R.id.btnBack)
        tvInputTitle = findViewById(R.id.tvInputTitle)
        edtInputValue = findViewById(R.id.edtInputValue)
        btnSave = findViewById(R.id.btnSave)

        cardWeight = findViewById(R.id.cardWeight)
        cardHeight = findViewById(R.id.cardHeight)
        cardBP = findViewById(R.id.cardBP)
        cardHeart = findViewById(R.id.cardHeart)
        cardOxygen = findViewById(R.id.cardOxygen)

        // 🔹 Back Button
        btnBack.setOnClickListener { finish() }

        // 🔹 Card Click Listeners
        cardWeight.setOnClickListener { updateInput("Weight", "Enter weight (kg)") }
        cardHeight.setOnClickListener { updateInput("Height", "Enter height (cm)") }
        cardBP.setOnClickListener { updateInput("Blood Pressure", "Enter BP (e.g. 120/80)") }
        cardHeart.setOnClickListener { updateInput("Heart Rate", "Enter heart rate (bpm)") }
        cardOxygen.setOnClickListener { updateInput("Oxygen Level", "Enter SPO2 (%)") }

        // 🔹 Save Button
        btnSave.setOnClickListener {
            val value = edtInputValue.text.toString().trim()

            if (value.isEmpty()) {
                Toast.makeText(this, "Please enter a value!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "$selectedCategory saved: $value",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    // 🔹 METHOD: Update UI on category click
    private fun updateInput(category: String, hint: String) {
        selectedCategory = category
        tvInputTitle.text = category
        edtInputValue.hint = hint
        edtInputValue.text.clear()
    }
}