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

class AddPersonalSavingsActivity : AppCompatActivity() {

    private val prefsName = "MontraWallet"

    private lateinit var amountInput: EditText
    private lateinit var vaultNameText: TextView
    private lateinit var savedAmountText: TextView
    private lateinit var walletBalanceText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_personal_savings)

        amountInput = findViewById(R.id.addSavingsAmountInput)
        vaultNameText = findViewById(R.id.addSavingsVaultName)
        savedAmountText = findViewById(R.id.addSavingsCurrentAmount)
        walletBalanceText = findViewById(R.id.addSavingsWalletBalance)

        findViewById<TextView>(R.id.addSavingsBackButton).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.addSavingsConfirmButton).setOnClickListener {
            performSaving()
        }

        updateDisplay()
    }

    private fun updateDisplay() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val name = prefs.getString("goalName", "My Savings Goal")
        val saved = prefs.getFloat("goalSaved", 0f)
        val balance = prefs.getFloat("balance", 0f)

        vaultNameText.text = name
        savedAmountText.text = String.format(
            Locale.getDefault(), "RM %.2f saved", saved
        )
        walletBalanceText.text = String.format(
            Locale.getDefault(), "RM %.2f", balance
        )
    }

    private fun performSaving() {
        val amount = amountInput.text.toString().toFloatOrNull()

        if (amount == null || amount <= 0f) {
            amountInput.error = "Please enter a valid amount"
            return
        }

        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val currentBalance = prefs.getFloat("balance", 0f)
        val currentSaved = prefs.getFloat("goalSaved", 0f)

        if (amount > currentBalance) {
            amountInput.error = "Insufficient wallet balance"
            Toast.makeText(
                this,
                "Your wallet balance is not enough!",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val updatedBalance = currentBalance - amount
        val updatedSaved = currentSaved + amount

        val editor = prefs.edit()
        editor.putFloat("balance", updatedBalance)
        editor.putFloat("goalSaved", updatedSaved)

        // Save transaction history
        val history = JSONArray(prefs.getString("history", "[]"))

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record = String.format(
            Locale.getDefault(),
            "PERSONAL SAVING | RM %.2f | %s",
            amount,
            date
        )

        val updatedHistory = JSONArray()
        updatedHistory.put(record)

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        editor.putString("history", updatedHistory.toString())

        // Award reward points when the goal is reached
        val target = prefs.getFloat("goalTarget", 0f)
        val alreadyClaimed = prefs.getBoolean("personalRewardClaimed", false)

        if (target > 0f && updatedSaved >= target && !alreadyClaimed) {
            val points = prefs.getInt("rewardPoints", 0)
            editor.putInt("rewardPoints", points + 100)
            editor.putBoolean("personalRewardClaimed", true)

            val rewardHistory = JSONArray(
                prefs.getString("rewardHistory", "[]")
            )

            rewardHistory.put("PERSONAL VAULT GOAL ACHIEVED | +100 POINTS")
            editor.putString("rewardHistory", rewardHistory.toString())
        }

        editor.apply()

        Toast.makeText(
            this,
            "Savings added successfully!",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }
}
