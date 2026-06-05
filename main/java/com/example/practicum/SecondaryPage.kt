package com.example.practicum

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondaryPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_secondary_page)
        
        // Handle window insets for edge-to-edge support
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize UI components
        val packingListDisplay = findViewById<TextView>(R.id.packingListDisplay)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Generate the display string by looping through the parallel arrays from MainActivity
        displayPackingList(packingListDisplay)

        // Navigation: Back to the first screen
        btnBack.setOnClickListener {
            finish()
        }
    }

    /**
     * Iterates through the parallel arrays and formats the data for display.
     * This fulfills the requirement to use parallel arrays and loops.
     */
    private fun displayPackingList(textView: TextView) {
        val displayText = StringBuilder()
        
        // Access the parallel arrays stored in MainActivity's companion object
        val names = MainActivity.itemNames
        val categories = MainActivity.categories
        val quantities = MainActivity.quantities
        val comments = MainActivity.comments

        if (names.isEmpty()) {
            displayText.append("Your packing list is currently empty.")
        } else {
            // Requirement: Use loops to process data from parallel arrays
            for (i in 0 until names.size) {
                displayText.append("Item ${i + 1}:\n")
                displayText.append("Name: ${names[i]}\n")
                displayText.append("Category: ${categories[i]}\n")
                displayText.append("Quantity: ${quantities[i]}\n")
                displayText.append("Comments: ${comments[i]}\n")
                displayText.append("----------------------------\n\n")
            }
        }

        // Update the TextView with the formatted list
        textView.text = displayText.toString()
    }
}