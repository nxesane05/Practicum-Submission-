package com.example.campsitecommander

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.postDelayed
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)

        // 3000 milliseconds = 3 seconds
        val displayLength = 3000L
        Handler(Looper.getMainLooper()).postDelayed(displayLength) {
            // Delay and Start Activity
            val btnDisplay = findViewById<Button>(R.id.button)
            val btnReturn = findViewById<Button>(R.id.button3)
            val btnTotal = findViewById<Button>(R.id.button2)

            btnDisplay.setOnClickListener {
                var output = ""
                for (i in 0 until MainActivity.itemNameArray.size) {
                    output += "Item Name: ${MainActivity.itemNameArray[i]}\n"
                    output += "Category: ${MainActivity.categoryArray[i]}\n"
                    output += "Quantity: ${MainActivity.QuantityArray[i]}\n"
                    output += "Comments: ${MainActivity.commentsArray[i]}\n\n"
                }
                // Logic to display output can be added here
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
