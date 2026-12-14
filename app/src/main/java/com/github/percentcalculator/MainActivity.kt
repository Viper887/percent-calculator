package com.github.percentcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.github.percentcalculator.R
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val etPercent = findViewById<EditText>(R.id.etPercent)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val number = etNumber.text.toString().replace(',', '.').toDoubleOrNull()
            val percent = etPercent.text.toString().replace(',', '.').toDoubleOrNull()

            if (number == null || percent == null) {
                tvResult.text = "Введіть коректні числа"
                return@setOnClickListener
            }

            val result = number * percent / 100.0
            val formatted = if (result % 1.0 == 0.0) {
                result.toLong().toString()
            } else {
                String.format(Locale.US, "%.4f", result).trimEnd('0').trimEnd('.')
            }
            tvResult.text = "Результат: $formatted"
        }
    }
}