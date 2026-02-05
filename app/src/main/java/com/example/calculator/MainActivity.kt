package com.example.calculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etInput: EditText
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etInput = findViewById(R.id.etInput)
        tvResult = findViewById(R.id.tvResult)
        val btnClear = findViewById<Button>(R.id.btnClear)

        val gridLayout = findViewById<GridLayout>(R.id.gridLayout)

        // Loop through all buttons in GridLayout
        for (i in 0 until gridLayout.childCount) {
            val view = gridLayout.getChildAt(i)
            if (view is Button) {
                view.setOnClickListener {
                    val value = view.text.toString()

                    if (value == "=") {
                        calculateResult()
                    } else {
                        etInput.append(value)
                    }
                }
            }
        }

        btnClear.setOnClickListener {
            etInput.setText("")
            tvResult.text = "0.0"
        }
    }

    private fun calculateResult() {
        try {
            val expression = etInput.text.toString()

            val result = evaluate(expression)

            // Always show float (12 → 12.0)
            tvResult.text = String.format("%.1f", result)

        } catch (e: Exception) {
            tvResult.text = "Error"
        }
    }
}
private fun evaluate(expression: String): Float {

    var operator = ' '
    var index = -1

    // Find operator
    for (i in expression.indices) {
        val c = expression[i]
        if (c == '+' || c == '-' || c == '*' || c == '/') {
            operator = c
            index = i
            break
        }
    }
    val num1 = expression.substring(0, index).toFloat()
    val num2 = expression.substring(index + 1).toFloat()

    return when (operator) {
        '+' -> num1 + num2
        '-' -> num1 - num2
        '*' -> num1 * num2
        '/' -> num1 / num2
        else -> 0f
    }
}



