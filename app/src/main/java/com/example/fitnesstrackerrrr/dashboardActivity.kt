package com.example.fitnesstrackerrrr

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Views
        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        val btnLogout = findViewById<ImageView>(R.id.btnLogout)
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAdd)
        val btnCalendar = findViewById<FloatingActionButton>(R.id.btnCalendar)

        // SharedPreferences se name load
        val sharedPref = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val name = sharedPref.getString("USER_NAME", "User")

        // Username show
        tvUserName.text = "Hello, $name!"

        // 👇 LOGOUT Button
        btnLogout.setOnClickListener {
            // SharedPreferences clear
            sharedPref.edit().clear().apply()

            // Back to Login Page
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // 👇 ADD BUTTON
        btnAdd.setOnClickListener {
            // Add new activity (jab banaoge)
             startActivity(Intent(this, AddDataActivity::class.java))
        }

        // 👇 CALENDAR BUTTON
        btnCalendar.setOnClickListener {
            // Fitness data page (jab banaoge)
            // startActivity(Intent(this, FitnessDataActivity::class.java))
        }
    }
}