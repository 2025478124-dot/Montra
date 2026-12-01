
package com.example.montra

import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OpenSharedVaultActivity : AppCompatActivity() {

    private val prefsName = "MontraWallet"

    private lateinit var vaultNameText: TextView
    private lateinit var totalAmountText: TextView
    private lateinit var targetAmountText: TextView
    private lateinit var yourContributionText: TextView
    private lateinit var partnerContributionText: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var percentageText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_open_shared_vault)

        vaultNameText = findViewById(R.id.openSharedVaultName)
        totalAmountText = findViewById(R.id.openSharedTotalAmount)
        targetAmountText = findViewById(R.id.openSharedTargetAmount)
        yourContributionText = findViewById(R.id.openYourContribution)
        partnerContributionText = findViewById(R.id.openPartnerContribution)
        progressBar = findViewById(R.id.openSharedProgress)
        percentageText = findViewById(R.id.openSharedPercentage)

        findViewById<TextView>(R.id.sharedVaultBackButton).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.openSharedAddButton).setOnClickListener {
            showAddContributionDialog()
        }

        updateDisplay()
    }

    private fun updateDisplay() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val name = prefs.getString("sharedVaultName", "Our Shared Goal")
        val target = prefs.getFloat("sharedTarget", 0f)
        val yourContribution = prefs.getFloat("yourContribution", 0f)
        val partnerContribution = prefs.getFloat("partnerContribution", 0f)

        val total = yourContribution + partnerContribution

        val percentage = if (target > 0f) {
            ((total / target) * 100).toInt().coerceIn(0, 100)
        } else {
            0
        }

        vaultNameText.text = name

        totalAmountText.text = String.format(
            Locale.getDefault(), "RM %.2f", total
        )

        targetAmountText.text = String.format(
            Locale.getDefault(), "Target: RM %.2f", target
        )

        yourContributionText.text = String.format(
            Locale.getDefault(), "RM %.2f", yourContribution
        )

        partnerContributionText.text = String.format(
            Locale.getDefault(), "RM %.2f", partnerContribution
        )

        progressBar.progress = percentage
        percentageText.text = "$percentage% completed"
    }

    private fun showAddContributionDialog() {
        val input = EditText(this).apply {
            hint = "Enter amount (RM)"
            inputType = InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        AlertDialog.Builder(this)
            .setTitle("Add Contribution")
            .setMessage("How much would you like to contribute?")
            .setView(input)
            .setPositiveButton("Confirm") { _, _ ->
                val amount = input.text.toString().toFloatOrNull()

                if (amount == null || amount <= 0f) {
                    Toast.makeText(
                        this,
                        "Please enter a valid amount",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    addContribution(amount)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun addContribution(amount: Float) {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val balance = prefs.getFloat("balance", 0f)

        if (amount > balance) {
            Toast.makeText(
                this,
                "Insufficient wallet balance!",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val yourContribution =
            prefs.getFloat("yourContribution", 0f)

        val partnerContribution =
            prefs.getFloat("partnerContribution", 0f)

        val target = prefs.getFloat("sharedTarget", 0f)

        val updatedContribution = yourContribution + amount
        val total = updatedContribution + partnerContribution
        val updatedBalance = balance - amount

        val editor = prefs.edit()

        editor.putFloat("balance", updatedBalance)
        editor.putFloat("yourContribution", updatedContribution)

        // Save transaction history
        val history = JSONArray(prefs.getString("history", "[]"))

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record = String.format(
            Locale.getDefault(),
            "SHARED SAVING | RM %.2f | %s",
            amount,
            date
        )

        val updatedHistory = JSONArray()
        updatedHistory.put(record)

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        editor.putString("history", updatedHistory.toString())

        // Award 200 points when shared target is reached
        val alreadyClaimed =
            prefs.getBoolean("sharedRewardClaimed", false)

        if (target > 0f && total >= target && !alreadyClaimed) {
            val points = prefs.getInt("rewardPoints", 0)

            editor.putInt("rewardPoints", points + 200)
            editor.putBoolean("sharedRewardClaimed", true)

            val rewardHistory = JSONArray(
                prefs.getString("rewardHistory", "[]")
            )

            rewardHistory.put(
                "SHARED VAULT GOAL ACHIEVED | +200 POINTS"
            )

            editor.putString("rewardHistory", rewardHistory.toString())
        }

        editor.apply()

        updateDisplay()

        Toast.makeText(
            this,
            "Contribution added successfully!",
            Toast.LENGTH_SHORT
        ).show()
    }
}
