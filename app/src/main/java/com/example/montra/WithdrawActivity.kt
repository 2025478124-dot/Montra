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

class WithdrawActivity : AppCompatActivity() {

    private lateinit var amountInput: EditText
    private lateinit var balancePreview: TextView

    private val prefsName = "MontraWallet"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_withdraw)

        amountInput = findViewById(R.id.withdrawAmountInput)
        balancePreview = findViewById(R.id.withdrawBalancePreview)

        val backButton =
            findViewById<TextView>(R.id.withdrawBackButton)

        val confirmButton =
            findViewById<Button>(R.id.withdrawConfirmButton)

        updateBalance()

        backButton.setOnClickListener {
            finish()
        }

        confirmButton.setOnClickListener {
            performWithdrawal()
        }
    }

    private fun updateBalance() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val balance = prefs.getFloat("balance", 0f)

        balancePreview.text = String.format(
            Locale.getDefault(),
            "RM %.2f",
            balance
        )
    }


    private fun performWithdrawal() {

        val amount = amountInput.text.toString().trim().toFloatOrNull()

        if (amount == null || !amount.isFinite() || amount <= 0f) {
            amountInput.error = "Please enter a valid amount"
            return
        }

        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val currentBalance = prefs.getFloat("balance", 0f)

        if (!currentBalance.isFinite() || currentBalance < 0f) {
            Toast.makeText(
                this,
                "Invalid wallet balance",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (amount > currentBalance) {
            amountInput.error = "Insufficient balance"
            Toast.makeText(
                this,
                "Insufficient wallet balance!",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val updatedBalance = currentBalance - amount

        // Save updated wallet balance
        prefs.edit()
            .putFloat("balance", updatedBalance)
            .apply()

        // Create transaction record
        val history = JSONArray(
            prefs.getString("history", "[]")
        )

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record = String.format(
            Locale.getDefault(),
            "WITHDRAW | RM %.2f | %s",
            amount,
            date
        )

        // Add newest transaction first
        val updatedHistory = JSONArray()
        updatedHistory.put(record)

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        prefs.edit()
            .putString("history", updatedHistory.toString())
            .apply()

        updateBalance()
        amountInput.text.clear()

        Toast.makeText(
            this,
            "Withdrawal successful!",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }

}
