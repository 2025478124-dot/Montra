package com.example.montra

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.content.Intent
import android.widget.Button
class VaultsActivity : AppCompatActivity() {

    private val prefsName = "MontraWallet"

    private lateinit var personalName: TextView
    private lateinit var personalAmount: TextView
    private lateinit var personalProgress: ProgressBar

    private lateinit var sharedName: TextView
    private lateinit var sharedAmount: TextView
    private lateinit var sharedProgress: ProgressBar

    private var goalName = ""
    private var goalTarget = 0.0
    private var goalSaved = 0.0

    private var sharedVaultName = ""
    private var partnerName = ""
    private var sharedTarget = 0.0
    private var yourContribution = 0.0
    private var partnerContribution = 0.0

    private var balance = 0.0
    private var rewardPoints = 0
    private var personalRewardClaimed = false
    private var sharedRewardClaimed = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vaults)

        personalName = findViewById(R.id.personalVaultName)
        personalAmount = findViewById(R.id.personalVaultAmount)
        personalProgress = findViewById(R.id.personalVaultProgress)

        sharedName = findViewById(R.id.sharedVaultName)
        sharedAmount = findViewById(R.id.sharedVaultAmount)
        sharedProgress = findViewById(R.id.sharedVaultProgress)

        findViewById<TextView>(R.id.vaultsBackButton)
            .setOnClickListener { finish() }

        findViewById<Button>(R.id.personalVaultButton).setOnClickListener {
            if (goalName.isEmpty()) {
                showCreatePersonalVault()
            } else {
                val intent = Intent(this, AddPersonalSavingsActivity::class.java)
                startActivity(intent)
            }
        }

        findViewById<Button>(R.id.sharedVaultButton).setOnClickListener {
            if (sharedVaultName.isEmpty()) {
                showCreateSharedVault()
            } else {
                val intent = Intent(this, OpenSharedVaultActivity::class.java)
                startActivity(intent)
            }
        }

        loadVaultData()
    }

    override fun onResume() {
        super.onResume()
        loadVaultData()
    }

    private fun loadVaultData() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        balance = prefs.getFloat("balance", 0f).toDouble()

        goalName = prefs.getString("goalName", "") ?: ""
        goalTarget = prefs.getFloat("goalTarget", 0f).toDouble()
        goalSaved = prefs.getFloat("goalSaved", 0f).toDouble()

        sharedVaultName =
            prefs.getString("sharedVaultName", "") ?: ""

        partnerName = prefs.getString("partnerName", "") ?: ""

        sharedTarget =
            prefs.getFloat("sharedTarget", 0f).toDouble()

        yourContribution =
            prefs.getFloat("yourContribution", 0f).toDouble()

        partnerContribution =
            prefs.getFloat("partnerContribution", 0f).toDouble()

        rewardPoints = prefs.getInt("rewardPoints", 0)

        personalRewardClaimed =
            prefs.getBoolean("personalRewardClaimed", false)

        sharedRewardClaimed =
            prefs.getBoolean("sharedRewardClaimed", false)

        updateVaultDisplay()
    }

    private fun updateVaultDisplay() {

        // Personal Vault
        if (goalName.isEmpty()) {
            personalName.text = "No Active Savings Goal"
            personalAmount.text = "RM 0.00"
            personalProgress.progress = 0

            findViewById<Button>(R.id.personalVaultButton).text =
                "Create Personal Vault"

        } else {
            val percentage =
                if (goalTarget > 0) {
                    ((goalSaved / goalTarget) * 100)
                        .toInt().coerceIn(0, 100)
                } else 0

            personalName.text = goalName

            personalAmount.text = String.format(
                Locale.getDefault(),
                "RM %.2f / RM %.2f",
                goalSaved,
                goalTarget
            )

            personalProgress.progress = percentage

            findViewById<Button>(R.id.personalVaultButton).text =
                if (goalSaved >= goalTarget) {
                    "Goal Achieved!"
                } else {
                    "Add Personal Savings"
                }
        }

        // Shared Vault
        if (sharedVaultName.isEmpty()) {
            sharedName.text = "No Active Shared Vault"
            sharedAmount.text = "RM 0.00"
            sharedProgress.progress = 0

            findViewById<Button>(R.id.sharedVaultButton).text =
                "Create Shared Vault"

        } else {
            val totalSaved = yourContribution + partnerContribution

            val percentage =
                if (sharedTarget > 0) {
                    ((totalSaved / sharedTarget) * 100)
                        .toInt().coerceIn(0, 100)
                } else 0

            sharedName.text = sharedVaultName

            sharedAmount.text = String.format(
                Locale.getDefault(),
                "RM %.2f / RM %.2f",
                totalSaved,
                sharedTarget
            )

            sharedProgress.progress = percentage

            findViewById<Button>(R.id.sharedVaultButton).text =
                "Open Shared Vault"
        }
    }

    // PERSONAL VAULT

    private fun showCreatePersonalVault() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 10, 40, 0)
        }

        val nameInput = EditText(this).apply {
            hint = "Savings goal name"
        }

        val targetInput = EditText(this).apply {
            hint = "Target amount (RM)"
            inputType = 8194
        }

        layout.addView(nameInput)
        layout.addView(targetInput)

        AlertDialog.Builder(this)
            .setTitle("Create Personal Vault")
            .setView(layout)
            .setPositiveButton("Create") { _, _ ->

                val name = nameInput.text.toString().trim()
                val target = targetInput.text.toString().toDoubleOrNull()

                if (name.isEmpty() || target == null || target <= 0) {
                    toast("Please enter valid details")
                    return@setPositiveButton
                }

                goalName = name
                goalTarget = target
                goalSaved = 0.0
                personalRewardClaimed = false

                saveVaultData()
                updateVaultDisplay()

                toast("Personal Vault created!")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAddPersonalSavings() {
        val input = EditText(this).apply {
            hint = "Enter savings amount (RM)"
            inputType = 8194
        }

        AlertDialog.Builder(this)
            .setTitle("Add Personal Savings")
            .setMessage(
                "Goal: $goalName\n" +
                        "Target: RM ${"%.2f".format(goalTarget)}\n" +
                        "Saved: RM ${"%.2f".format(goalSaved)}"
            )
            .setView(input)
            .setPositiveButton("Add") { _, _ ->

                val amount = input.text.toString().toDoubleOrNull()

                if (amount == null || amount <= 0) {
                    toast("Please enter a valid amount")
                } else if (amount > balance) {
                    toast("Insufficient wallet balance")
                } else if (goalSaved >= goalTarget) {
                    toast("Goal already achieved!")
                } else if (amount > goalTarget - goalSaved) {
                    toast("Amount exceeds remaining goal")
                } else {
                    balance -= amount
                    goalSaved += amount

                    saveBalance()
                    saveTransaction("VAULT CONTRIBUTION", amount)

                    if (goalSaved >= goalTarget &&
                        !personalRewardClaimed
                    ) {
                        personalRewardClaimed = true
                        awardReward("Personal Vault: $goalName", 100)
                    }

                    saveVaultData()
                    updateVaultDisplay()

                    toast("Savings added successfully!")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // SHARED VAULT

    private fun showCreateSharedVault() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 10, 40, 0)
        }

        val vaultInput = EditText(this).apply {
            hint = "Vault name"
        }

        val partnerInput = EditText(this).apply {
            hint = "Partner name"
        }

        val targetInput = EditText(this).apply {
            hint = "Target amount (RM)"
            inputType = 8194
        }

        layout.addView(vaultInput)
        layout.addView(partnerInput)
        layout.addView(targetInput)

        AlertDialog.Builder(this)
            .setTitle("Create Shared Vault")
            .setMessage("Start saving together!")
            .setView(layout)
            .setPositiveButton("Create") { _, _ ->

                val vault = vaultInput.text.toString().trim()
                val partner = partnerInput.text.toString().trim()
                val target = targetInput.text.toString().toDoubleOrNull()

                if (vault.isEmpty() || partner.isEmpty() ||
                    target == null || target <= 0
                ) {
                    toast("Please enter valid details")
                } else {
                    sharedVaultName = vault
                    partnerName = partner
                    sharedTarget = target

                    yourContribution = 0.0
                    partnerContribution = 0.0
                    sharedRewardClaimed = false

                    saveVaultData()
                    updateVaultDisplay()

                    toast("Shared Vault created!")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showSharedVaultOptions() {
        val total = yourContribution + partnerContribution

        AlertDialog.Builder(this)
            .setTitle(sharedVaultName)
            .setMessage(
                "Partner: $partnerName\n\n" +
                        "Target: RM ${"%.2f".format(sharedTarget)}\n" +
                        "Total Saved: RM ${"%.2f".format(total)}\n\n" +
                        "Your Contribution: RM ${"%.2f".format(yourContribution)}\n" +
                        "$partnerName's Contribution: RM ${"%.2f".format(partnerContribution)}"
            )
            .setPositiveButton("My Contribution") { _, _ ->
                showSharedContribution(false)
            }
            .setNeutralButton("Partner Contribution") { _, _ ->
                showSharedContribution(true)
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun showSharedContribution(isPartner: Boolean) {
        val input = EditText(this).apply {
            hint = "Enter contribution amount (RM)"
            inputType = 8194
        }

        val remaining =
            sharedTarget - yourContribution - partnerContribution

        val title = if (isPartner) {
            "$partnerName's Contribution"
        } else {
            "My Contribution"
        }

        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage("Remaining target: RM ${"%.2f".format(remaining)}")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->

                val amount = input.text.toString().toDoubleOrNull()

                if (amount == null || amount <= 0) {
                    toast("Please enter a valid amount")
                } else if (amount > remaining) {
                    toast("Amount exceeds remaining target")
                } else if (!isPartner && amount > balance) {
                    toast("Insufficient wallet balance")
                } else {

                    if (isPartner) {
                        partnerContribution += amount
                        saveTransaction("PARTNER CONTRIBUTION", amount)
                    } else {
                        yourContribution += amount
                        balance -= amount

                        saveBalance()
                        saveTransaction("SHARED VAULT CONTRIBUTION", amount)
                    }

                    val newTotal =
                        yourContribution + partnerContribution

                    if (newTotal >= sharedTarget &&
                        !sharedRewardClaimed
                    ) {
                        sharedRewardClaimed = true
                        awardReward("Shared Vault: $sharedVaultName", 200)
                    }

                    saveVaultData()
                    updateVaultDisplay()

                    toast("Contribution recorded!")
                    showSharedVaultOptions()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // SAVE DATA

    private fun saveVaultData() {
        getSharedPreferences(prefsName, MODE_PRIVATE)
            .edit()
            .putString("goalName", goalName)
            .putFloat("goalTarget", goalTarget.toFloat())
            .putFloat("goalSaved", goalSaved.toFloat())
            .putString("sharedVaultName", sharedVaultName)
            .putString("partnerName", partnerName)
            .putFloat("sharedTarget", sharedTarget.toFloat())
            .putFloat("yourContribution", yourContribution.toFloat())
            .putFloat("partnerContribution", partnerContribution.toFloat())
            .putInt("rewardPoints", rewardPoints)
            .putBoolean("personalRewardClaimed", personalRewardClaimed)
            .putBoolean("sharedRewardClaimed", sharedRewardClaimed)
            .apply()
    }

    private fun saveBalance() {
        getSharedPreferences(prefsName, MODE_PRIVATE)
            .edit()
            .putFloat("balance", balance.toFloat())
            .apply()
    }

    private fun saveTransaction(type: String, amount: Double) {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val history = JSONArray(prefs.getString("history", "[]"))

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record = "$type | RM ${"%.2f".format(amount)} | $date"

        val updatedHistory = JSONArray()
        updatedHistory.put(record)

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        prefs.edit().putString("history", updatedHistory.toString()).apply()
    }

    private fun awardReward(name: String, points: Int) {
        rewardPoints += points

        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)
        val history = JSONArray(prefs.getString("rewardHistory", "[]"))

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val updatedHistory = JSONArray()
        updatedHistory.put("$name - +$points points - $date")

        for (i in 0 until history.length()) {
            updatedHistory.put(history.getString(i))
        }

        prefs.edit()
            .putString("rewardHistory", updatedHistory.toString())
            .putInt("rewardPoints", rewardPoints)
            .apply()

        AlertDialog.Builder(this)
            .setTitle("Congratulations!")
            .setMessage(
                "You achieved your savings goal!\n\n" +
                        "Reward earned: $points points\n" +
                        "Total points: $rewardPoints"
            )
            .setPositiveButton("Awesome!", null)
            .show()
    }

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
