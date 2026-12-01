package com.example.montra

import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class TransactionHistoryActivity : AppCompatActivity() {

    private val prefsName = "MontraWallet"

    private lateinit var transactionList: LinearLayout
    private lateinit var totalCount: TextView
    private lateinit var emptyText: TextView

    private lateinit var filterAll: TextView
    private lateinit var filterDeposit: TextView
    private lateinit var filterWithdraw: TextView
    private lateinit var filterSavings: TextView

    private lateinit var monthlyIncome: TextView
    private lateinit var monthlyExpenses: TextView
    private lateinit var monthlySavings: TextView
    private lateinit var monthlyNet: TextView

    private lateinit var searchInput: EditText

    private var allTransactions = JSONArray()
    private var currentFilter = "ALL"

    private val emerald = Color.rgb(85, 214, 160)
    private val navy = Color.rgb(11, 20, 36)
    private val cardColor = Color.rgb(23, 38, 58)
    private val grey = Color.rgb(176, 190, 197)
    private val white = Color.WHITE
    private val red = Color.rgb(255, 120, 120)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaction_history)

        findViewById<TextView>(R.id.historyBackButton)
            .setOnClickListener {
                finish()
            }

        transactionList = findViewById(R.id.transactionList)
        totalCount = findViewById(R.id.totalTransactionCount)
        emptyText = findViewById(R.id.emptyHistoryText)

        filterAll = findViewById(R.id.filterAll)
        filterDeposit = findViewById(R.id.filterDeposit)
        filterWithdraw = findViewById(R.id.filterWithdraw)
        filterSavings = findViewById(R.id.filterSavings)

        monthlyIncome = findViewById(R.id.monthlyIncome)
        monthlyExpenses = findViewById(R.id.monthlyExpenses)
        monthlySavings = findViewById(R.id.monthlySavings)
        monthlyNet = findViewById(R.id.monthlyNet)

        searchInput = findViewById(R.id.transactionSearchInput)

        loadTransactions()
        calculateMonthlySummary()

        // SEARCH BAR
        searchInput.addTextChangedListener(
            object : android.text.TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    displayTransactions()
                }

                override fun afterTextChanged(
                    s: android.text.Editable?
                ) {}
            }
        )

        // FILTER BUTTONS
        filterAll.setOnClickListener {
            currentFilter = "ALL"
            updateFilterButtons()
            displayTransactions()
        }

        filterDeposit.setOnClickListener {
            currentFilter = "DEPOSIT"
            updateFilterButtons()
            displayTransactions()
        }

        filterWithdraw.setOnClickListener {
            currentFilter = "WITHDRAW"
            updateFilterButtons()
            displayTransactions()
        }

        filterSavings.setOnClickListener {
            currentFilter = "SAVINGS"
            updateFilterButtons()
            displayTransactions()
        }

        updateFilterButtons()
        displayTransactions()
    }

    // LOAD TRANSACTIONS
    private fun loadTransactions() {

        val prefs = getSharedPreferences(
            prefsName,
            MODE_PRIVATE
        )

        allTransactions = JSONArray(
            prefs.getString("history", "[]")
        )

        totalCount.text =
            "${allTransactions.length()} Transactions"
    }

    // CHECK SAVINGS CATEGORY
    private fun isSavingsTransaction(type: String): Boolean {

        val text = type.uppercase()

        return text.contains("SAVING") ||
                text.contains("SAVINGS") ||
                text.contains("VAULT") ||
                text.contains("CONTRIBUTION")
    }

    // GET AMOUNT
    private fun getAmount(record: String): Double {

        val parts = record.split(" | ")

        if (parts.size < 2) return 0.0

        val amountText = parts[1]
            .replace("RM", "")
            .replace(",", "")
            .trim()

        return amountText.toDoubleOrNull() ?: 0.0
    }

    // GET TRANSACTION DATE
    private fun getTransactionDate(record: String): Date? {

        val parts = record.split(" | ")

        if (parts.size < 3) return null

        val dateText = parts[2].trim()

        val formats = listOf(
            "dd/MM/yyyy HH:mm",
            "dd/MM/yyyy"
        )

        for (format in formats) {

            try {

                val formatter = SimpleDateFormat(
                    format,
                    Locale.getDefault()
                )

                formatter.isLenient = false

                return formatter.parse(dateText)

            } catch (e: Exception) {
                // Try next format
            }
        }

        return null
    }

    // CHECK CURRENT MONTH
    private fun isCurrentMonth(record: String): Boolean {

        val transactionDate =
            getTransactionDate(record) ?: return false

        val transactionCalendar = Calendar.getInstance()
        transactionCalendar.time = transactionDate

        val currentCalendar = Calendar.getInstance()

        return transactionCalendar.get(Calendar.MONTH) ==
                currentCalendar.get(Calendar.MONTH) &&
                transactionCalendar.get(Calendar.YEAR) ==
                currentCalendar.get(Calendar.YEAR)
    }

    // CALCULATE MONTHLY SUMMARY
    private fun calculateMonthlySummary() {

        var income = 0.0
        var expenses = 0.0
        var savings = 0.0

        for (i in 0 until allTransactions.length()) {

            val record = allTransactions.optString(i)

            if (!isCurrentMonth(record)) continue

            val parts = record.split(" | ")

            val type = parts
                .getOrElse(0) { "" }
                .uppercase()

            val amount = getAmount(record)

            when {

                type.contains("DEPOSIT") -> {
                    income += amount
                }

                isSavingsTransaction(type) -> {
                    savings += amount
                }

                type.contains("WITHDRAW") || type.contains("EXPENSE") -> {
                    expenses += amount
                }
            }
        }

        val netCashFlow = income - expenses - savings

        monthlyIncome.text = formatRM(income)
        monthlyExpenses.text = formatRM(expenses)
        monthlySavings.text = formatRM(savings)
        monthlyNet.text = formatRM(netCashFlow)

        monthlyNet.setTextColor(
            if (netCashFlow >= 0) emerald else red
        )
    }

    // FORMAT MONEY
    private fun formatRM(amount: Double): String {

        return String.format(
            Locale.getDefault(),
            "RM %.2f",
            amount
        )
    }

    // UPDATE FILTER BUTTONS
    private fun updateFilterButtons() {

        val buttons = listOf(
            filterAll to "ALL",
            filterDeposit to "DEPOSIT",
            filterWithdraw to "WITHDRAW",
            filterSavings to "SAVINGS"
        )

        for ((button, filter) in buttons) {

            if (currentFilter == filter) {

                button.setBackgroundColor(emerald)
                button.setTextColor(navy)
                button.setTypeface(null, Typeface.BOLD)

            } else {

                button.setBackgroundColor(cardColor)
                button.setTextColor(grey)
                button.setTypeface(null, Typeface.NORMAL)
            }
        }
    }

    // DISPLAY TRANSACTIONS
    private fun displayTransactions() {

        transactionList.removeAllViews()

        val searchQuery = searchInput.text
            .toString()
            .trim()
            .lowercase()

        val filteredTransactions = ArrayList<String>()

        for (i in 0 until allTransactions.length()) {

            val record = allTransactions.optString(i)

            val parts = record.split(" | ")

            val type = parts
                .getOrElse(0) { "" }
                .uppercase()

            val matchesFilter = when (currentFilter) {

                "ALL" -> true

                "DEPOSIT" -> type.contains("DEPOSIT")

                "WITHDRAW" -> type.contains("WITHDRAW") || type.contains("EXPENSE")

                "SAVINGS" -> isSavingsTransaction(type)

                else -> true
            }

            val matchesSearch =
                record.lowercase().contains(searchQuery)

            if (matchesFilter && matchesSearch) {
                filteredTransactions.add(record)
            }
        }

        // EMPTY STATE
        if (filteredTransactions.isEmpty()) {

            emptyText.visibility = View.VISIBLE

            emptyText.text = if (searchQuery.isNotEmpty()) {

                "No transactions found"

            } else {

                when (currentFilter) {

                    "DEPOSIT" -> "No deposits yet"

                    "WITHDRAW" -> "No withdrawals yet"

                    "SAVINGS" -> "No savings transactions yet"

                    else -> "No transactions yet"
                }
            }

        } else {

            emptyText.visibility = View.GONE
        }

        // CREATE TRANSACTION CARDS
        for (record in filteredTransactions) {

            createTransactionCard(record)
        }
    }

    // CREATE TRANSACTION CARD
    private fun createTransactionCard(record: String) {

        val parts = record.split(" | ")

        val type = parts.getOrElse(0) { "TRANSACTION" }
        val amount = parts.getOrElse(1) { "" }
        val date = parts.getOrElse(2) { "" }
        val category = parts.getOrElse(3) { "" }

        val isDeposit = type.contains("DEPOSIT", true)
        val isSavings = isSavingsTransaction(type)

        val amountColor = when {

            isDeposit -> emerald

            isSavings -> emerald

            else -> red
        }

        val card = LinearLayout(this).apply {

            orientation = LinearLayout.VERTICAL

            setPadding(20, 20, 20, 20)

            setBackgroundColor(cardColor)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            params.bottomMargin = 12

            layoutParams = params
        }

        // TRANSACTION TITLE
        val title = TextView(this).apply {

            text = type

            textSize = 16f

            setTypeface(null, Typeface.BOLD)

            setTextColor(
                if (isDeposit || isSavings) emerald else white
            )
        }

        // TRANSACTION AMOUNT
        val amountText = TextView(this).apply {

            text = amount

            textSize = 20f

            setTypeface(null, Typeface.BOLD)

            setTextColor(amountColor)

            setPadding(0, 8, 0, 8)
        }

        // TRANSACTION DATE
        val dateText = TextView(this).apply {

            text = date

            textSize = 12f

            setTextColor(grey)
        }
        // EXPENSE CATEGORY
        val categoryText = TextView(this).apply {

            text = if (category.startsWith("CATEGORY:")) {
                category
            } else {
                ""
            }

            textSize = 13f
            setTextColor(emerald)

            setPadding(0, 4, 0, 8)
        }

        card.addView(title)
        card.addView(amountText)
        card.addView(dateText)

        if (category.isNotEmpty()) {
            card.addView(categoryText)
        }

        // OPEN TRANSACTION DETAIL
        card.setOnClickListener {

            val intent = android.content.Intent(
                this,
                TransactionDetailActivity::class.java
            )

            intent.putExtra("type", type)
            intent.putExtra("amount", amount)
            intent.putExtra("date", date)

            val transactionId = "MTR-" +
                    record.hashCode().toString().replace("-", "")

            intent.putExtra("transactionId", transactionId)

            val detailCategory = when {

                type.contains("EXPENSE", true) ->
                    category.removePrefix("CATEGORY:").trim()

                type.contains("DEPOSIT", true) ->
                    "Wallet Deposit"

                type.contains("WITHDRAW", true) ->
                    "Wallet Withdrawal"

                type.contains("PERSONAL", true) ->
                    "Personal Vault"

                type.contains("SHARED", true) ->
                    "Shared Vault"

                else -> "Savings"
            }

            intent.putExtra("category", detailCategory)

            startActivity(intent)
        }

        transactionList.addView(card)
    }
}
