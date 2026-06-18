package com.thetilda.tipcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val amountInput = findViewById<EditText>(R.id.amountInput)
        val tipInput = findViewById<EditText>(R.id.tipInput)
        val peopleInput = findViewById<EditText>(R.id.peopleInput)
        val roundingGroup = findViewById<RadioGroup>(R.id.roundingGroup)
        val calcBtn = findViewById<Button>(R.id.calcBtn)
        val tipResult = findViewById<TextView>(R.id.tipResult)
        val totalResult = findViewById<TextView>(R.id.totalResult)
        val perPersonResult = findViewById<TextView>(R.id.perPersonResult)

        calcBtn.setOnClickListener {
            val amountStr = amountInput.text.toString().trim().replace(',', '.')
            val tipStr = tipInput.text.toString().trim()
            val peopleStr = peopleInput.text.toString().trim()

            val amount = amountStr.toDoubleOrNull()
            if (amountStr.isEmpty() || amount == null || amount < 0) {
                showError("Введите корректную сумму счета")
                return@setOnClickListener
            }

            val tipPercent = if (tipStr.isEmpty()) 15 else tipStr.toIntOrNull() ?: -1
            if (tipPercent !in 5..30) {
                showError("Процент чаевых: целое число от 5 до 30")
                return@setOnClickListener
            }

            val people = if (peopleStr.isEmpty()) 1 else peopleStr.toIntOrNull() ?: -1
            if (people !in 1..20) {
                showError("Количество человек: от 1 до 20")
                return@setOnClickListener
            }

            val rawTip = amount * tipPercent / 100.0
            val tip = when (roundingGroup.checkedRadioButtonId) {
                R.id.roundDown -> floor(rawTip)
                R.id.roundUp -> ceil(rawTip)
                R.id.roundNearest -> rawTip.roundToInt().toDouble()
                else -> rawTip
            }

            val total = amount + tip
            val perPerson = total / people

            tipResult.text = "Чаевые: ${fmt(tip)}"
            totalResult.text = "Итого: ${fmt(total)}"
            perPersonResult.text = "На каждого: ${fmt(perPerson)}"
        }
    }

    private fun showError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    private fun fmt(v: Double): String = String.format(Locale("ru"), "%.2f", v)
}
