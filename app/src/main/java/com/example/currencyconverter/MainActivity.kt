package com.example.currencyconverter

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var editFrom: EditText
    private lateinit var editTo: EditText

    // 💱 Bảng tỷ giá cố định (tính theo USD)
    private val rates = mapOf(
        "USD" to 1.0,
        "VND" to 24000.0,
        "EUR" to 0.93,
        "JPY" to 155.0,
        "KRW" to 1370.0,
        "GBP" to 0.79,
        "AUD" to 1.5,
        "CAD" to 1.38,
        "CNY" to 7.1,
        "SGD" to 1.35
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        editFrom = findViewById(R.id.editFrom)
        editTo = findViewById(R.id.editTo)

        val currencies = rates.keys.toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        // Sự kiện thay đổi giá trị
        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                convertCurrency()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        editFrom.addTextChangedListener(watcher)
        spinnerFrom.onItemSelectedListener = simpleListener()
        spinnerTo.onItemSelectedListener = simpleListener()
    }

    private fun simpleListener() = object : AdapterView.OnItemSelectedListener {
        override fun onItemSelected(p0: AdapterView<*>?, p1: android.view.View?, p2: Int, p3: Long) {
            convertCurrency()
        }

        override fun onNothingSelected(p0: AdapterView<*>?) {}
    }

    private fun convertCurrency() {
        val from = spinnerFrom.selectedItem.toString()
        val to = spinnerTo.selectedItem.toString()
        val amount = editFrom.text.toString().toDoubleOrNull() ?: 0.0

        val result = amount / rates[from]!! * rates[to]!!
        editTo.setText(String.format("%.2f", result))
    }
}
