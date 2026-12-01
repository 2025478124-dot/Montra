package com.example.montra

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var walletBalance: TextView
    private lateinit var vaultSummary: TextView
    private lateinit var vaultProgress: ProgressBar
    private lateinit var budgetAmount: TextView
    private lateinit var budgetSpent: TextView
    private lateinit var budgetRemaining: TextView
    private lateinit var budgetProgress: ProgressBar
    private lateinit var budgetWarning: TextView

    private var balance = 0.0

    // Personal Vault
    private var goalName = ""
    private var goalTarget = 0.0
    private var goalSaved = 0.0

    // Shared Vault
    private var sharedVaultName = ""
    private var partnerName = ""
    private var sharedTarget = 0.0
    private var yourContribution = 0.0
    private var partnerContribution = 0.0

    // Rewards
    private var rewardPoints = 0
    private var personalRewardClaimed = false
    private var sharedRewardClaimed = false
    private var monthlyBudget = 0.0
    private var totalSpent = 0.0

    private val transactions = mutableListOf<String>()
    private val rewardHistory = mutableListOf<String>()

    private val prefs by lazy {
        getSharedPreferences("MontraWallet", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        walletBalance = findViewById(R.id.walletBalance)
        vaultSummary = findViewById(R.id.vaultSummary)
        vaultProgress = findViewById(R.id.vaultProgress)
        budgetAmount = findViewById(R.id.budgetAmount)
        budgetSpent = findViewById(R.id.budgetSpent)
        budgetRemaining = findViewById(R.id.budgetRemaining)
        budgetProgress = findViewById(R.id.budgetProgress)
        budgetWarning = findViewById(R.id.budgetWarning)

        loadData()
        calculateMonthlyExpenses()
        updateBalance()
        updateVaultDisplay()
        updateBudgetDisplay()

        // Deposit
        findViewById<Button>(R.id.depositButton).setOnClickListener {
            startActivity(Intent(this, DepositActivity::class.java))
        }

        // Withdraw
        findViewById<Button>(R.id.withdrawButton).setOnClickListener {
            startActivity(Intent(this, WithdrawActivity::class.java))
        }
        // Set Monthly Budget
        findViewById<Button>(R.id.setBudgetButton).setOnClickListener {
            showSetBudgetDialog()
        }
        // Add Expense
        findViewById<Button>(R.id.addExpenseButton).setOnClickListener {
            showAddExpenseDialog()
        }

        // Personal Vault
        findViewById<Button>(R.id.createVaultButton).setOnClickListener {
            if (goalName.isEmpty()) {
                showCreateVaultDialog()
            } else {
                showAddSavingsDialog()
            }
        }

        // Shared Vault
        findViewById<Button>(R.id.sharedVaultButton).setOnClickListener {
            showSharedVaultDialog()
        }

        // Rewards
        findViewById<Button>(R.id.rewardsButton).setOnClickListener {
            showRewardsDialog()
        }

        // ==================================
        // BOTTOM NAVIGATION
        // ==================================

        // Home
        findViewById<TextView>(R.id.navHome).setOnClickListener {
            toast("Home")
        }

        // Vaults
        findViewById<TextView>(R.id.navVaults).setOnClickListener {
            startActivity(Intent(this, VaultsActivity::class.java))
        }

        // Activity - Transaction History
        findViewById<TextView>(R.id.navActivity).setOnClickListener {
            startActivity(
                Intent(this, TransactionHistoryActivity::class.java)
            )
        }

        // Profile
        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    // Refresh data when returning to Home
    override fun onResume() {
        super.onResume()

        loadData()
        calculateMonthlyExpenses()
        updateBalance()
        updateVaultDisplay()
        updateBudgetDisplay()
    }

    // ==================================
    // LOAD AND SAVE DATA
    // ==================================

    private fun loadData() {

        balance = prefs.getFloat("balance", 0f).toDouble()
        monthlyBudget = prefs.getFloat("monthlyBudget", 0f).toDouble()

        goalName = prefs.getString("goalName", "") ?: ""
        goalTarget = prefs.getFloat("goalTarget", 0f).toDouble()
        goalSaved = prefs.getFloat("goalSaved", 0f).toDouble()

        sharedVaultName =
            prefs.getString("sharedVaultName", "") ?: ""

        partnerName =
            prefs.getString("partnerName", "") ?: ""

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

        transactions.clear()
        rewardHistory.clear()

        try {
            val history = JSONArray(
                prefs.getString("history", "[]")
            )

            for (i in 0 until history.length()) {
                transactions.add(history.getString(i))
            }

            val rewards = JSONArray(
                prefs.getString("rewardHistory", "[]")
            )

            for (i in 0 until rewards.length()) {
                rewardHistory.add(rewards.getString(i))
            }

        } catch (e: Exception) {
            transactions.clear()
            rewardHistory.clear()
        }
    }

    private fun saveData() {

        prefs.edit()
            .putFloat("balance", balance.toFloat())
            .putFloat("monthlyBudget", monthlyBudget.toFloat())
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
            .putString("history", JSONArray(transactions).toString())
            .putString("rewardHistory", JSONArray(rewardHistory).toString())
            .apply()
    }

    // ==================================
    // WALLET
    // ==================================

    private fun updateBalance() {
        walletBalance.text = String.format(
            Locale.getDefault(),
            "RM %.2f",
            balance
        )
    }
    private fun updateBudgetDisplay() {

        budgetAmount.text = "RM ${"%.2f".format(monthlyBudget)}"

        budgetSpent.text = "Spent: RM ${"%.2f".format(totalSpent)}"

        val remaining = monthlyBudget - totalSpent

        budgetRemaining.text =
            "Remaining: RM ${"%.2f".format(remaining)}"

        val percentage = if (monthlyBudget > 0) {
            ((totalSpent / monthlyBudget) * 100)
                .toInt()
                .coerceAtLeast(0)
        } else {
            0
        }

        budgetProgress.progress = percentage.coerceAtMost(100)

        budgetWarning.text = when {
            monthlyBudget <= 0 -> "Set your monthly budget to get started."
            totalSpent > monthlyBudget -> "⚠ You have exceeded your monthly budget!"
            percentage >= 80 -> "⚠ Warning! You have used 80% of your budget."
            else -> "You're managing your budget well!"
        }

        budgetRemaining.setTextColor(
            if (remaining < 0) {
                android.graphics.Color.parseColor("#FF7878")
            } else {
                android.graphics.Color.parseColor("#55D6A0")
            }
        )
    }


    private fun calculateMonthlyExpenses() {

        totalSpent = 0.0

        val dateFormat = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        )

        val currentCalendar = java.util.Calendar.getInstance()
        val currentMonth = currentCalendar.get(java.util.Calendar.MONTH)
        val currentYear = currentCalendar.get(java.util.Calendar.YEAR)

        for (transaction in transactions) {

            val parts = transaction.split(" | ")

            if (parts.size >= 3 && parts[0] == "EXPENSE") {

                val amount = parts[1]
                    .removePrefix("RM ")
                    .toDoubleOrNull() ?: 0.0

                val transactionDate = try {
                    dateFormat.parse(parts[2])
                } catch (e: Exception) {
                    null
                }

                if (transactionDate != null) {

                    val transactionCalendar =
                        java.util.Calendar.getInstance()

                    transactionCalendar.time = transactionDate

                    if (
                        transactionCalendar.get(java.util.Calendar.MONTH) == currentMonth &&
                        transactionCalendar.get(java.util.Calendar.YEAR) == currentYear
                    ) {
                        totalSpent += amount
                    }
                }
            }
        }
    }



    private fun showAddExpenseDialog() {

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 20, 40, 0)

        // Expense Amount
        val amountInput = EditText(this)
        amountInput.hint = "Amount (RM)"
        amountInput.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        // Expense Category
        val categories = arrayOf(
            "Select Category",
            "Food",
            "Transport",
            "Shopping",
            "Bills",
            "Education",
            "Health",
            "Entertainment",
            "Others"
        )

        val categorySpinner = Spinner(this)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        categorySpinner.adapter = adapter

        layout.addView(amountInput)
        layout.addView(categorySpinner)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Add Expense")
            .setMessage(
                "Wallet Balance: RM ${"%.2f".format(balance)}"
            )
            .setView(layout)
            .setPositiveButton("Confirm", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val amount =
                        amountInput.text.toString().toDoubleOrNull()

                    val category =
                        categorySpinner.selectedItem.toString()

                    if (amount == null || amount <= 0) {

                        amountInput.error = "Enter a valid amount"

                    } else if (category == "Select Category") {

                        toast("Please select an expense category")

                    } else if (amount > balance) {

                        amountInput.error = "Insufficient wallet balance"

                    } else {

                        balance -= amount

                        saveExpenseTransaction(amount, category)

                        calculateMonthlyExpenses()
                        updateBalance()
                        updateBudgetDisplay()

                        toast("Expense recorded successfully!")

                        dialog.dismiss()
                    }
                }
        }

        dialog.show()
    }
    private fun showSetBudgetDialog() {

        val input = EditText(this)

        input.inputType =
            android.text.InputType.TYPE_CLASS_NUMBER or
                    android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL

        input.hint = "Enter your monthly budget (RM)"

        val dialog = AlertDialog.Builder(this)
            .setTitle("Set Monthly Budget")
            .setMessage("How much is your monthly budget?")
            .setView(input)
            .setPositiveButton("Save", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val amount = input.text.toString().toDoubleOrNull()

                    if (amount == null || amount <= 0) {

                        input.error = "Please enter a valid amount"

                    } else {

                        monthlyBudget = amount

                        calculateMonthlyExpenses()
                        saveData()
                        updateBudgetDisplay()

                        Toast.makeText(
                            this,
                            "Monthly budget saved!",
                            Toast.LENGTH_SHORT
                        ).show()

                        dialog.dismiss()
                    }
                }
        }

        dialog.show()
    }



    private fun saveTransaction(type: String, amount: Double) {

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record =
            "$type | RM ${"%.2f".format(amount)} | $date"

        transactions.add(0, record)
        saveData()
    }
    private fun saveExpenseTransaction(
        amount: Double,
        category: String
    ) {

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record =
            "EXPENSE | RM ${"%.2f".format(amount)} | $date | CATEGORY: $category"

        transactions.add(0, record)

        saveData()
    }

    private fun showTransactionDialog(type: String) {

        val input = EditText(this)
        input.hint = "Enter amount (RM)"
        input.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        AlertDialog.Builder(this)
            .setTitle(type)
            .setMessage("Enter amount:")
            .setView(input)
            .setPositiveButton("Confirm") { _, _ ->

                val amount =
                    input.text.toString().toDoubleOrNull()

                if (amount == null || amount <= 0) {
                    toast("Please enter a valid amount")

                } else if (type == "Deposit") {

                    balance += amount
                    saveTransaction("DEPOSIT", amount)
                    toast("Deposit successful!")

                } else {

                    if (amount > balance) {
                        toast("Insufficient wallet balance")
                    } else {
                        balance -= amount
                        saveTransaction("WITHDRAW", amount)
                        toast("Withdrawal successful!")
                    }
                }

                updateBalance()
                saveData()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // ==================================
    // PERSONAL VAULT
    // ==================================


    private fun showCreateVaultDialog() {

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 20, 50, 0)

        val nameInput = EditText(this)
        nameInput.hint = "Savings goal name"

        val targetInput = EditText(this)
        targetInput.hint = "Target amount (RM)"
        targetInput.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        layout.addView(nameInput)
        layout.addView(targetInput)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Create Personal Vault")
            .setMessage("Set your savings goal")
            .setView(layout)
            .setPositiveButton("Create", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val name = nameInput.text.toString().trim()
                    val target = targetInput.text.toString()
                        .toDoubleOrNull()

                    if (name.isEmpty()) {

                        nameInput.error = "Please enter a vault name"

                    } else if (
                        target == null ||
                        !target.isFinite() ||
                        target <= 0
                    ) {

                        targetInput.error = "Enter a valid target amount"

                    } else {

                        goalName = name
                        goalTarget = target
                        goalSaved = 0.0
                        personalRewardClaimed = false

                        saveData()
                        updateVaultDisplay()

                        toast("Personal Vault created!")

                        dialog.dismiss()
                    }
                }
        }

        dialog.show()
    }



    private fun showAddSavingsDialog() {

        val input = EditText(this)
        input.hint = "Enter savings amount (RM)"
        input.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        val dialog = AlertDialog.Builder(this)
            .setTitle("Add Personal Savings")
            .setMessage(
                "Goal: $goalName\n" +
                        "Target: RM ${"%.2f".format(goalTarget)}\n" +
                        "Saved: RM ${"%.2f".format(goalSaved)}"
            )
            .setView(input)
            .setPositiveButton("Add", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val amount = input.text.toString()
                        .toDoubleOrNull()

                    when {
                        amount == null ||
                                !amount.isFinite() ||
                                amount <= 0 -> {
                            input.error = "Please enter a valid amount"
                        }

                        goalSaved >= goalTarget -> {
                            toast("Goal already achieved!")
                        }

                        amount > balance -> {
                            input.error = "Insufficient wallet balance"
                        }

                        amount > goalTarget - goalSaved -> {
                            input.error = "Amount exceeds remaining goal"
                        }

                        else -> {
                            balance -= amount
                            goalSaved += amount

                            saveTransaction("VAULT CONTRIBUTION", amount)

                            updateBalance()
                            updateVaultDisplay()

                            if (goalSaved >= goalTarget &&
                                !personalRewardClaimed
                            ) {
                                personalRewardClaimed = true

                                awardReward(
                                    "Personal Vault: $goalName",
                                    100
                                )
                            }

                            saveData()
                            toast("Savings added successfully!")

                            dialog.dismiss()
                        }
                    }
                }
        }

        dialog.show()
    }


    private fun updateVaultDisplay() {

        if (goalName.isEmpty()) {

            vaultSummary.text = "No active savings goal"
            vaultProgress.progress = 0

            findViewById<Button>(R.id.createVaultButton).text =
                "Create Savings Goal"

        } else {

            val percentage =
                if (goalTarget > 0) {
                    ((goalSaved / goalTarget) * 100)
                        .toInt()
                        .coerceIn(0, 100)
                } else {
                    0
                }

            vaultProgress.progress = percentage

            vaultSummary.text =
                "$goalName\n" +
                        "Saved: RM ${"%.2f".format(goalSaved)} / " +
                        "RM ${"%.2f".format(goalTarget)}\n" +
                        "Progress: $percentage%"

            findViewById<Button>(R.id.createVaultButton).text =
                if (goalSaved >= goalTarget) {
                    "Goal Achieved!"
                } else {
                    "Add Savings"
                }
        }
    }

    // ==================================
    // SHARED VAULT
    // ==================================

    private fun showSharedVaultDialog() {

        if (sharedVaultName.isEmpty()) {
            showCreateSharedVaultDialog()
            return
        }

        val totalSaved =
            yourContribution + partnerContribution

        val percentage =
            if (sharedTarget > 0) {
                ((totalSaved / sharedTarget) * 100)
                    .toInt()
                    .coerceIn(0, 100)
            } else {
                0
            }

        AlertDialog.Builder(this)
            .setTitle("🤝 $sharedVaultName")
            .setMessage(
                "Partner: $partnerName\n\n" +
                        "Target: RM ${"%.2f".format(sharedTarget)}\n" +
                        "Total Saved: RM ${"%.2f".format(totalSaved)}\n" +
                        "Progress: $percentage%\n\n" +
                        "Your Contribution: RM ${"%.2f".format(yourContribution)}\n" +
                        "$partnerName's Contribution: RM ${"%.2f".format(partnerContribution)}"
            )
            .setPositiveButton("My Contribution") { _, _ ->
                showSharedContributionDialog(false)
            }
            .setNeutralButton("Partner Contribution") { _, _ ->
                showSharedContributionDialog(true)
            }
            .setNegativeButton("Close", null)
            .show()
    }


    private fun showCreateSharedVaultDialog() {

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 20, 50, 0)

        val vaultInput = EditText(this)
        vaultInput.hint = "Vault name"

        val partnerInput = EditText(this)
        partnerInput.hint = "Partner name"

        val targetInput = EditText(this)
        targetInput.hint = "Target amount (RM)"
        targetInput.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        layout.addView(vaultInput)
        layout.addView(partnerInput)
        layout.addView(targetInput)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Create Shared Vault")
            .setMessage("Start saving together!")
            .setView(layout)
            .setPositiveButton("Create", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val vault = vaultInput.text.toString().trim()
                    val partner = partnerInput.text.toString().trim()
                    val target = targetInput.text.toString()
                        .toDoubleOrNull()

                    when {
                        vault.isEmpty() -> {
                            vaultInput.error = "Please enter vault name"
                        }

                        partner.isEmpty() -> {
                            partnerInput.error = "Please enter partner name"
                        }

                        target == null ||
                                !target.isFinite() ||
                                target <= 0 -> {
                            targetInput.error = "Enter a valid target amount"
                        }

                        else -> {
                            sharedVaultName = vault
                            partnerName = partner
                            sharedTarget = target

                            yourContribution = 0.0
                            partnerContribution = 0.0
                            sharedRewardClaimed = false

                            saveData()
                            toast("Shared Vault created!")

                            dialog.dismiss()
                            showSharedVaultDialog()
                        }
                    }
                }
        }

        dialog.show()
    }


    private fun showSharedContributionDialog(isPartner: Boolean) {

        val input = EditText(this)
        input.hint = "Enter contribution amount (RM)"
        input.inputType =
            InputType.TYPE_CLASS_NUMBER or
                    InputType.TYPE_NUMBER_FLAG_DECIMAL

        val totalSaved = yourContribution + partnerContribution
        val remaining = sharedTarget - totalSaved

        val title = if (isPartner) {
            "$partnerName's Contribution"
        } else {
            "My Contribution"
        }

        val dialog = AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(
                "Remaining target: RM ${"%.2f".format(remaining)}"
            )
            .setView(input)
            .setPositiveButton("Add", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val amount = input.text.toString()
                        .toDoubleOrNull()

                    when {
                        amount == null ||
                                !amount.isFinite() ||
                                amount <= 0 -> {
                            input.error = "Please enter a valid amount"
                        }

                        remaining <= 0 -> {
                            toast("Shared Vault goal already achieved!")
                        }

                        amount > remaining -> {
                            input.error = "Amount exceeds remaining target"
                        }

                        !isPartner && amount > balance -> {
                            input.error = "Insufficient wallet balance"
                        }

                        else -> {
                            if (isPartner) {

                                partnerContribution += amount

                                saveTransaction(
                                    "PARTNER CONTRIBUTION",
                                    amount
                                )

                            } else {

                                yourContribution += amount
                                balance -= amount

                                saveTransaction(
                                    "SHARED VAULT CONTRIBUTION",
                                    amount
                                )

                                updateBalance()
                            }

                            val newTotal =
                                yourContribution + partnerContribution

                            if (newTotal >= sharedTarget &&
                                !sharedRewardClaimed
                            ) {
                                sharedRewardClaimed = true

                                awardReward(
                                    "Shared Vault: $sharedVaultName",
                                    200
                                )
                            }

                            saveData()
                            toast("Contribution recorded!")

                            dialog.dismiss()
                            showSharedVaultDialog()
                        }
                    }
                }
        }

        dialog.show()
    }


    // ==================================
    // MONTRA REWARDS
    // ==================================

    private fun awardReward(
        rewardName: String,
        points: Int
    ) {

        rewardPoints += points

        val date = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val record =
            "$rewardName - +$points points - $date"

        rewardHistory.add(0, record)

        saveData()

        AlertDialog.Builder(this)
            .setTitle("🎉 Congratulations!")
            .setMessage(
                "You have achieved your savings goal!\n\n" +
                        "Reward earned: $points points\n\n" +
                        "Total points: $rewardPoints"
            )
            .setPositiveButton("Awesome!", null)
            .show()
    }

    private fun showRewardsDialog() {

        val historyText = if (rewardHistory.isEmpty()) {
            "No rewards earned yet."
        } else {
            rewardHistory.joinToString("\n\n")
        }

        AlertDialog.Builder(this)
            .setTitle("🏆 Montra Rewards")
            .setMessage(
                "YOUR REWARD POINTS\n\n" +
                        "$rewardPoints points\n\n" +
                        "REWARD RULES\n" +
                        "Personal Vault: 100 points\n" +
                        "Shared Vault: 200 points\n\n" +
                        "REWARD HISTORY\n\n" +
                        historyText
            )
            .setPositiveButton("Close", null)
            .show()
    }

    // ==================================
    // VAULT INFORMATION
    // ==================================

    private fun showVaultInfo() {

        if (goalName.isEmpty()) {

            toast("You have no active personal vault")

        } else {

            AlertDialog.Builder(this)
                .setTitle("Personal Vault")
                .setMessage(
                    "Goal: $goalName\n\n" +
                            "Target: RM ${"%.2f".format(goalTarget)}\n" +
                            "Saved: RM ${"%.2f".format(goalSaved)}"
                )
                .setPositiveButton("OK", null)
                .show()
        }
    }

    // ==================================
    // TOAST
    // ==================================

    private fun toast(message: String) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
