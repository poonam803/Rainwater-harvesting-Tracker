package com.example.jaltracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val roofArea = findViewById<EditText>(R.id.roofArea)
        val rainfall = findViewById<EditText>(R.id.rainfall)
        val runoff = findViewById<EditText>(R.id.runoff)

        val calculateBtn = findViewById<Button>(R.id.calculateBtn)

        val resultText = findViewById<TextView>(R.id.resultText)

        val waterTank = findViewById<ProgressBar>(R.id.waterTank)

        val monthlyReport = findViewById<TextView>(R.id.monthlyReport)

        calculateBtn.setOnClickListener {

            val roof = roofArea.text.toString().toDoubleOrNull()
            val rain = rainfall.text.toString().toDoubleOrNull()
            val run = runoff.text.toString().toDoubleOrNull()

            if (roof == null || rain == null || run == null) {

                Toast.makeText(
                    this,
                    "Please enter valid numeric values",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val waterSaved = roof * rain * run

                resultText.text =
                    "Water Saved = %.2f Litres".format(waterSaved)

                val tankLevel =
                    (waterSaved / 100).toInt().coerceIn(0, 100)

                waterTank.progress = tankLevel

                val monthly =
                    waterSaved * 30

                monthlyReport.text =
                    "Estimated Monthly Saving = %.2f Litres".format(monthly)
            }
        }
    }
}