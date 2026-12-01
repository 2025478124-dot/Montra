package com.example.montra

import android.os.Bundle
import android.text.InputType
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private val prefsName = "MontraWallet"

    private lateinit var userNameText: TextView
    private lateinit var userEmailText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        userNameText = findViewById(R.id.profileUserName)
        userEmailText = findViewById(R.id.profileUserEmail)

        loadProfile()

        findViewById<TextView>(R.id.profileBackButton).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.profilePersonalInfo).setOnClickListener {
            showPersonalInformation()
        }

        findViewById<TextView>(R.id.profileSecurity).setOnClickListener {
            showSecurity()
        }

        findViewById<TextView>(R.id.profileNotifications).setOnClickListener {
            showNotifications()
        }

        findViewById<TextView>(R.id.profileAbout).setOnClickListener {
            showAbout()
        }

        findViewById<Button>(R.id.profileLogoutButton).setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun loadProfile() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        userNameText.text = prefs.getString("profileName", "MONTRA USER")
        userEmailText.text = prefs.getString("profileEmail", "user@montra.com")
    }

    private fun showPersonalInformation() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 12, 24, 0)
        }

        val nameInput = EditText(this).apply {
            hint = "Enter your name"
            setText(prefs.getString("profileName", "MONTRA USER"))
            isSingleLine = true        }

        val emailInput = EditText(this).apply {
            hint = "Enter your email"
            setText(prefs.getString("profileEmail", "user@montra.com"))
            inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            isSingleLine = true        }

        layout.addView(nameInput)
        layout.addView(emailInput)

        AlertDialog.Builder(this)
            .setTitle("Personal Information")
            .setView(layout)
            .setPositiveButton("Save") { _, _ ->

                val name = nameInput.text.toString().trim()
                val email = emailInput.text.toString().trim()

                if (name.isEmpty() || email.isEmpty() || !email.contains("@")) {
                    Toast.makeText(
                        this,
                        "Please enter a valid name and email",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    prefs.edit()
                        .putString("profileName", name)
                        .putString("profileEmail", email)
                        .apply()

                    loadProfile()

                    Toast.makeText(
                        this,
                        "Profile updated!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showSecurity() {
        AlertDialog.Builder(this)
            .setTitle("Security")
            .setMessage(
                "Your MONTRA account security settings.\n\n" +
                        "Password management will be available " +
                        "when Firebase Authentication is connected."
            )
            .setPositiveButton("Okay", null)
            .show()
    }

    private fun showNotifications() {
        val prefs = getSharedPreferences(prefsName, MODE_PRIVATE)

        val checkBox = CheckBox(this).apply {
            text = "Enable notifications"
            setTextColor(android.graphics.Color.WHITE)
            isChecked = prefs.getBoolean("notificationsEnabled", true)
            setPadding(24, 20, 24, 20)
        }

        AlertDialog.Builder(this)
            .setTitle("Notifications")
            .setView(checkBox)
            .setPositiveButton("Save") { _, _ ->
                prefs.edit()
                    .putBoolean("notificationsEnabled", checkBox.isChecked)
                    .apply()

                Toast.makeText(
                    this,
                    if (checkBox.isChecked)
                        "Notifications enabled"
                    else
                        "Notifications disabled",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }


    private fun showAbout() {

        val message =
            "MONTRA\n" +
                    "Your Money, Your Control.\n\n" +
                    "ABOUT THE APP\n" +
                    "MONTRA is a personal finance and savings " +
                    "application designed to help users manage " +
                    "their money efficiently.\n\n" +

                    "KEY FEATURES\n" +
                    "• Wallet Management\n" +
                    "• Deposit and Withdrawal\n" +
                    "• Transaction History\n" +
                    "• Monthly Budget Management\n" +
                    "• Expense Tracking\n" +
                    "• Personal Savings Vault\n" +
                    "• Shared Savings Vault\n" +
                    "• Rewards System\n\n" +

                    "APPLICATION INFORMATION\n" +
                    "App Name: MONTRA\n" +
                    "Version: 1.0\n" +
                    "Category: Finance\n\n" +

                    "MONTRA — Your Money, Your Control."

        AlertDialog.Builder(this)
            .setTitle("About MONTRA")
            .setMessage(message)
            .setPositiveButton("Close", null)
            .show()
    }


    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Log Out")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Yes") { _, _ ->
                Toast.makeText(
                    this,
                    "Login authentication is not connected yet.",
                    Toast.LENGTH_LONG
                ).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
