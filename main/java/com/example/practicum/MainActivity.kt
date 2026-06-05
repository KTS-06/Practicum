package com.example.practicum

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Global companion object to store parallel arrays for access across screens
    companion object {
        val itemNames = ArrayList<String>()
        val categories = ArrayList<String>()
        val quantities = ArrayList<Int>()
        val comments = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Handle window insets for edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Bind UI components using IDs from activity_main.xml
        val etItemName = findViewById<EditText>(R.id.etItemName)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val etComments = findViewById<EditText>(R.id.etComments)
        val btnAddToList = findViewById<Button>(R.id.btnAddToList)
        val btnViewList = findViewById<Button>(R.id.btnViewList)
        val btnExitApp = findViewById<Button>(R.id.btnExitApp)

        // Logic to add item to the parallel arrays
        btnAddToList.setOnClickListener {
            val name = etItemName.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val quantityStr = etQuantity.text.toString().trim()
            val comment = etComments.text.toString().trim()

            // Error Handling: Check for empty fields
            if (name.isEmpty() || category.isEmpty() || quantityStr.isEmpty() || comment.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val quantity = quantityStr.toInt()
                
                // Adding data to parallel arrays
                itemNames.add(name)
                categories.add(category)
                quantities.add(quantity)
                comments.add(comment)

                Toast.makeText(this, "$name added to list!", Toast.LENGTH_SHORT).show()

                // Clear input fields for next entry
                etItemName.text.clear()
                etCategory.text.clear()
                etQuantity.text.clear()
                etComments.text.clear()

            } catch (e: NumberFormatException) {
                // Error Handling: Invalid number format for quantity
                Toast.makeText(this, "Please enter a valid number for quantity", Toast.LENGTH_SHORT).show()
            }
        }

        // Navigate to the second screen
        btnViewList.setOnClickListener {
            if (itemNames.isEmpty()) {
                Toast.makeText(this, "Your packing list is empty!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, SecondaryPage::class.java)
                startActivity(intent)
            }
        }

        // Exit the application
        btnExitApp.setOnClickListener {
            finishAffinity()
        }
    }
}