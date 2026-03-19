package com.example.randomnumber

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // UI Elements
        val minInput = findViewById<EditText>(R.id.editMin)
        val maxInput = findViewById<EditText>(R.id.editMax)
        val button = findViewById<Button>(R.id.btnGenerate)
        val resultText = findViewById<TextView>(R.id.textResult)

        // Button click logic
        button.setOnClickListener {
            val minStr = minInput.text.toString()
            val maxStr = maxInput.text.toString()

            if (minStr.isNotEmpty() && maxStr.isNotEmpty()) {

                val min = minStr.toInt()
                val max = maxStr.toInt()

                if (min <= max) {
                    val randomNumber = Random.nextInt(min, max + 1)
                    resultText.text = "Result: $randomNumber"
                } else {
                    resultText.text = "Min should be ≤ Max"
                }

            } else {
                resultText.text = "Enter both values"
            }
        }
    }
}