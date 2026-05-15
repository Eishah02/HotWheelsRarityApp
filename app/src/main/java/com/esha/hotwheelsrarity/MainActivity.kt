package com.esha.hotwheelsrarity

import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This makes the app full screen behind the status bar. Yes, my intention.
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // linking the switches and button
        val paintSwitch = findViewById<Switch>(R.id.switch_paint)
        val tiresSwitch = findViewById<Switch>(R.id.switch_tires)
        val checkButton = findViewById<Button>(R.id.button_check)

        checkButton.setOnClickListener {
            // both switched on = super treasure hunt
            if (paintSwitch.isChecked && tiresSwitch.isChecked) {
                Toast.makeText(this, "SUPER TREASURE HUNT FOUND", Toast.LENGTH_SHORT).show()
            } else if (paintSwitch.isChecked) {
                // only paint means its still a treasure hunt
                Toast.makeText(this, "TREASURE HUNT FOUND", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Normal Mainline Car", Toast.LENGTH_SHORT).show()
            }
        }
    }
}