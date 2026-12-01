package com.example.montra

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DepositActivity : AppCompatActivity() {

    private lateinit var amountInput: EditText
    private lateinit var balancePreview: TextView

    private val prefsName = "MontraWallet"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deposit)

        amountInput = findViewById(R.id.depositAmountInput)
        balancePreview = findViewById(R.id.depositBalancePreview)

        amountInput.inputType =
            android.text.InputType.TYPE_CLASS_NUMBER or
                    android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        amountInput.isFocusableInTouchMode = true
        amountInput.requestFocus()

        amountInput.post {
            val imm = getSystemService(
                android.content.Context.INPUT_METHOD_SERVICE
            ) as android.view.inputmethod.InputMethodManager

            imm.showSoftInput(
                amountInput,
                android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT
            )
        }

        val backButton = findViewById<TextView>(R.id.depositBackButton)
        val confirmButton = findViewById<Button>(R.id.depositConfirmButton)

        updateBalance()

        backButton.setOnClickListener { finish() }
        confirmButton.setOnClickListener { performDeposit() }
    }

    private fun updateBalance() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val balance = prefs.getFloat("balance", 0f)

        balancePreview.text =
            String.format(Locale.getDefault(), "RM %.2f", balance)
    }


    private fun performDeposit() {
        val amount = amountInput.text.toString().trim().toFloatOrNull()

        if (amount == null || !amount.isFinite() || amount <= 0f) {
            amountInput.error = "Please enter a valid amount"
            return
        }

        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val currentBalance = prefs.getFloat("balance", 0f)

        if (!currentBalance.isFinite() || currentBalance < 0f) {
            Toast.makeText(this, "Invalid wallet balance", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedBalance = currentBalance + amount

        if (!updatedBalance.isFinite()) {
            amountInput.error = "Amount is too large"
            return
        }

        // Update wallet balance
        prefs.edit().putFloat("balance", updatedBalance).apply()

        // Save transaction history
        val history = JSONArray(prefs.getString("history", "[]"))

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record = String.format(
            Locale.getDefault(),
            "DEPOSIT | RM %.2f | %s",
            amount,
            date
        )

        // Add newest transaction at the top
        val updatedHistory = JSONArray()
        updatedHistory.put(record)

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        prefs.edit().putString("history", updatedHistory.toString()).apply()

        updateBalance()
        amountInput.text.clear()

        Toast.makeText(
            this,
            "Deposit successful!",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }

}
