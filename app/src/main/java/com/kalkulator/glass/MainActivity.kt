package com.kalkulator.glass

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scrollView = ScrollView(this)
        val linearLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 16)
        }
        scrollView.addView(linearLayout)

        val editText = EditText(this).apply {
            hint = "Masukkan angka"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }
        linearLayout.addView(editText)

        val button1 = Button(this).apply { text = "1" }
        val button2 = Button(this).apply { text = "2" }
        val button3 = Button(this).apply { text = "3" }
        val button4 = Button(this).apply { text = "4" }
        val button5 = Button(this).apply { text = "5" }
        val button6 = Button(this).apply { text = "6" }
        val button7 = Button(this).apply { text = "7" }
        val button8 = Button(this).apply { text = "8" }
        val button9 = Button(this).apply { text = "9" }
        val button0 = Button(this).apply { text = "0" }
        val buttonPlus = Button(this).apply { text = "+" }
        val buttonMinus = Button(this).apply { text = "-" }
        val buttonMultiply = Button(this).apply { text = "*" }
        val buttonDivide = Button(this).apply { text = "/" }
        val buttonEqual = Button(this).apply { text = "=" }
        val buttonClear = Button(this).apply { text = "C" }

        val buttons = listOf(button1, button2, button3, button4, button5, button6, button7, button8, button9, button0, buttonPlus, buttonMinus, buttonMultiply, buttonDivide, buttonEqual, buttonClear)

        buttons.forEach { button ->
            linearLayout.addView(button)
            button.setOnClickListener {
                when (button.text) {
                    "=" -> calculateResult(editText)
                    "C" -> editText.text.clear()
                    else -> editText.append(button.text)
                }
            }
        }

        setContentView(scrollView)
    }

    private fun calculateResult(editText: EditText) {
        try {
            val expression = editText.text.toString()
            val result = evaluateExpression(expression)
            Toast.makeText(this, "Hasil: $result", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(this, "Error: Invalid Expression", Toast.LENGTH_LONG).show()
        }
    }

    private fun evaluateExpression(expression: String): Double {
        return when {
            expression.contains("+") -> {
                val parts = expression.split("+")
                parts[0].toDouble() + parts[1].toDouble()
            }
            expression.contains("-") -> {
                val parts = expression.split("-")
                parts[0].toDouble() - parts[1].toDouble()
            }
            expression.contains("*") -> {
                val parts = expression.split("*")
                parts[0].toDouble() * parts[1].toDouble()
            }
            expression.contains("/") -> {
                val parts = expression.split("/")
                parts[0].toDouble() / parts[1].toDouble()
            }
            else -> throw NumberFormatException()
        }
    }
}