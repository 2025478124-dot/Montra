package com.example.montra

import android.os.Bundle
import android.graphics.Color
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button

class TransactionDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaction_detail)

        // Back button
        findViewById<TextView>(R.id.detailBackButton)
            .setOnClickListener {
                finish()
            }

        // Receive transaction information
        val type = intent.getStringExtra("type") ?: "TRANSACTION"
        val amount = intent.getStringExtra("amount") ?: "RM 0.00"
        val date = intent.getStringExtra("date") ?: "-"
        val transactionId = intent.getStringExtra("transactionId") ?: "-"
        val category = intent.getStringExtra("category") ?: "Wallet"

        // Connect UI
        val statusText = findViewById<TextView>(R.id.detailStatusText)
        val amountText = findViewById<TextView>(R.id.detailAmount)
        val typeText = findViewById<TextView>(R.id.detailTransactionType)
        val idText = findViewById<TextView>(R.id.detailTransactionId)
        val dateText = findViewById<TextView>(R.id.detailDate)
        val categoryText = findViewById<TextView>(R.id.detailCategory)

        // Display information
        statusText.text = "Transaction Successful"
        amountText.text = amount
        typeText.text = type
        idText.text = transactionId
        dateText.text = date
        categoryText.text = category

        // Amount colour
        when {
            type.contains("DEPOSIT", true) -> {
                amountText.setTextColor(Color.rgb(85, 214, 160))
            }

            type.contains("SAVING", true) ||
                    type.contains("VAULT", true) ||
                    type.contains("CONTRIBUTION", true) -> {
                amountText.setTextColor(Color.rgb(85, 214, 160))
            }

            else -> {
                amountText.setTextColor(Color.rgb(255, 120, 120))
            }
        }

        // Share Receipt
        val shareButton = findViewById<Button>(R.id.shareReceiptButton)

        shareButton.setOnClickListener {

            val receipt = """
                MONTRA TRANSACTION RECEIPT

                Transaction Successful

                Transaction Type: $type
                Amount: $amount
                Transaction ID: $transactionId
                Date & Time: $date
                Category: $category

                Thank you for using MONTRA!
            """.trimIndent()

            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "MONTRA Transaction Receipt")
            shareIntent.putExtra(Intent.EXTRA_TEXT, receipt)

            startActivity(Intent.createChooser(shareIntent, "Share Receipt"))
        }
    }
}