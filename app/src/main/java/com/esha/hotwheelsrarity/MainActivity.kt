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

        // Linking the switches and button from the design
        val paintSwitch = findViewById<Switch>(R.id.switch_paint)
        val tiresSwitch = findViewById<Switch>(R.id.switch_tires)
        val checkButton = findViewById<Button>(R.id.button_check)

        // What happens when you click the "CHECK CAR RARITY" button
        checkButton.setOnClickListener {
            if (paintSwitch.isChecked && tiresSwitch.isChecked) {
                Toast.makeText(this, "SUPER TREASURE HUNT FOUND", Toast.LENGTH_SHORT).show()
            } else if (paintSwitch.isChecked) {
                Toast.makeText(this, "TREASURE HUNT FOUND", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Normal Mainline Car", Toast.LENGTH_SHORT).show()
            }
        }
    }
}