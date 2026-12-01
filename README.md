# 💰 MONTRA — Your Money, Your Control.

<p align="center">
  A Personal Finance and Savings Management Android Application
</p>

---

## 🎓 Student and Assignment Information

| Item | Details |
|---|---|
| Student Name | MUHAMMAD AINUL HAKIM BIN ISMAIL |
| Student ID | 2025478124 |
| Class | CS2703B2 |
| Course | ICT602 – Mobile Technology and Development |
| Assignment | Individual Assignment |
| Application Name | MONTRA |
| Application Theme | Personal Finance and Savings Management |

---

## 📌 1. Project Overview

MONTRA is a personal finance and savings management Android application developed to help users manage their daily finances, monitor expenses, organize budgets, and achieve their savings goals.

The application provides an integrated platform where users can manage their wallet, track financial transactions, create personal savings goals, and collaborate with others through a shared savings vault.

MONTRA aims to encourage better financial habits through a simple, organized, and user-friendly mobile application.

## ❗ 2. Problem Statement

Managing personal finances can be challenging, especially for individuals who do not have a proper system to monitor their income, expenses, and savings.

Some common problems include:

- Difficulty tracking daily spending and financial transactions.
- Lack of awareness of monthly spending limits.
- Difficulty maintaining consistent savings habits.
- Limited organization when managing personal savings goals.
- Difficulty monitoring contributions when saving money with another person.

MONTRA was developed to address these challenges by providing financial management and savings features in one application.

## 👥 3. Target Users

MONTRA is designed for:

1. **Students** — To manage limited allowances, track daily expenses, and save money.
2. **Young Adults** — To develop better financial management habits.
3. **Working Individuals** — To monitor monthly budgets and personal savings.
4. **Couples and Friends** — To manage shared savings goals and monitor contributions together.
5. **Individuals Who Want to Save Money** — To organize personal savings targets and track progress.

## 🎯 4. Project Objectives

- To provide an easy-to-use personal finance management platform.
- To help users monitor their wallet balance and transactions.
- To encourage responsible spending through budget management.
- To help users set and achieve personal savings goals.
- To support collaborative savings through a shared savings vault.
- To motivate users through a rewards and points system.

## ✨ 5. Key Features

### 5.1 Wallet Management

- View current wallet balance.
- Deposit money into the wallet.
- Withdraw money from the wallet.

### 5.2 Transaction Management

- View transaction history.
- View detailed transaction information.
- Share transaction receipts.

### 5.3 Budget Management

- Set monthly budgets.
- Monitor monthly spending.
- Track remaining budgets.
- Receive budget alerts.

### 5.4 Expense Tracking

- Record daily expenses.
- Categorize expenses.
- Monitor spending activities.

### 5.5 Personal Savings Vault

- Create personal savings goals.
- Set target savings amounts.
- Track savings progress.
- Contribute money towards savings goals.

### 5.6 Shared Savings Vault

- Create shared savings goals with another person.
- Set shared savings targets.
- Track individual contributions.
- Monitor overall savings progress.

### 5.7 Rewards System

- Earn reward points by achieving savings goals.
- View rewards and points information.

### 5.8 User Profile

- View and manage profile information.
- Access security information.
- Manage notification preferences.
- View application information.

## 📸 6. Application Screenshots

The following screenshots demonstrate the main interfaces of MONTRA.

### 6.1 Home Screen

![MONTRA Home Screen](screenshots/Home%20Screen.png)

### 6.2 Wallet and Budget

![Wallet and Budget](screenshots/Wallet%20&%20Budget.png)

### 6.3 Transaction History

![Transaction History](screenshots/Transaction%20History.png)

### 6.4 Transaction Details

![Transaction Details](screenshots/Transaction%20Details.png)

### 6.5 Personal Savings Vault

![Personal Savings Vault](screenshots/Personal%20Savings%20Vault.png)

### 6.6 Shared Savings Vault

![Shared Savings Vault](screenshots/Shared%20Savings%20Vault.png)

### 6.7 Profile and About

![Profile and About](screenshots/Profile.png)

### 6.8 Launcher Icon

![MONTRA Launcher Icon](screenshots/montra%20logo.png)

## ⚙️ 7. System Logic and Processing Rules

MONTRA processes financial activities using the following rules:

| Function | Processing Logic |
|---|---|
| Deposit | Adds the entered amount to the wallet balance. |
| Withdrawal | Deducts the amount from the wallet balance if sufficient funds are available. |
| Expense | Deducts the expense amount from the wallet balance and records its category. |
| Budget | Calculates the remaining budget by subtracting monthly expenses from the budget limit. |
| Personal Savings | Adds contributions to the selected personal savings goal. |
| Shared Savings | Updates the shared savings total and records contributions. |
| Transaction History | Stores and displays transaction records with relevant details. |
| Rewards | Updates reward points when the applicable savings goal is achieved. |

### 7.1 Financial Processing Rules and Edge Cases

MONTRA applies validation and processing rules to ensure that financial activities are calculated accurately.

The following rules are applied:

1. **Wallet Balance:** The wallet balance is updated whenever a deposit, withdrawal or expense transaction is performed.
2. **Deposit:** Only positive amounts are accepted and added to the current wallet balance.
3. **Withdrawal:** The withdrawal amount must not exceed the available wallet balance.
4. **Expense:** Expenses are deducted from the wallet balance and recorded under the selected category.
5. **Monthly Budget:** The remaining budget is calculated by subtracting the total recorded expenses for the current month from the monthly budget limit.
6. **Personal Savings:** Contributions increase the selected savings goal progress and cannot exceed the remaining target.
7. **Shared Savings:** Each contribution is recorded and reflected in the shared savings progress and individual contribution records.
8. **Rewards:** Reward points are updated when the applicable savings achievement conditions are met.

These processing rules help maintain consistent financial records and prevent invalid financial operations.

### Expected Outputs

The application displays updated information after successful operations, including:

- Updated wallet balance.
- Updated transaction history.
- Updated monthly budget and remaining amount.
- Updated personal savings progress.
- Updated shared savings progress.
- Reward points when applicable.
- Transaction details and shareable receipts.

## 🛡️ 8. Input Validation and Error Handling

MONTRA includes input validation to reduce incorrect financial entries and prevent invalid operations.

| Input | Validation Rule |
|---|---|
| Deposit Amount | Must be entered and greater than RM0. |
| Withdrawal Amount | Must be greater than RM0 and cannot exceed the available wallet balance. |
| Expense Amount | Must be greater than RM0 and cannot exceed the available wallet balance. |
| Budget Amount | Must be a valid positive amount. |
| Savings Goal Name | Cannot be empty. |
| Savings Target | Must be a valid positive amount. |
| Savings Contribution | Must be greater than RM0 and cannot exceed the applicable available amount or remaining target. |
| Shared Vault Details | Vault name, partner name and target amount must be valid. |

### Error Handling

The application uses validation checks and user feedback to handle invalid inputs and financial operations.

Examples include:

- Empty amount: Requests the user to enter an amount.
- Invalid or non-positive amount: Rejects the input.
- Insufficient wallet balance: Prevents an unsupported withdrawal or expense.
- Empty savings goal name: Requests a valid name.
- Contribution exceeding the remaining target: Prevents an excessive contribution.

## 📱 9. Mobile Features and Application Structure

MONTRA is developed as an Android mobile application with different functional destinations.

### Main Application Destinations

1. **Home** — Displays wallet information, financial summaries and budget information.
2. **Vaults** — Provides access to personal and shared savings goals.
3. **Profile** — Provides profile settings and application information.

### Local Data Storage

MONTRA uses Android SharedPreferences to store and retrieve application data locally.

This allows the application to retain relevant information, such as wallet balance, savings information and transaction records, between application sessions.

### Android Mobile Integration

The application also includes a sharing function that uses Android's share functionality to allow users to share transaction receipts.

## 🎨 10. Interface Design and Accessibility

MONTRA uses a consistent visual identity to provide a clear and organized financial management experience.

### Design Theme

- Application theme: Personal Finance and Savings Management.
- Main visual identity: Dark navy and green.
- Interface style: Simple, modern and organized.
- Layout hierarchy: Important financial information is presented clearly.
- Launcher icon: Custom MONTRA icon featuring an emerald-green "M" and money-inspired visual elements.

### Usability Considerations

- Clear labels for financial information.
- Readable text and organized layouts.
- Consistent visual elements across application screens.
- Input validation feedback to help users correct mistakes.
- Responsive and usable layouts tested on different Android screen sizes, including Phone and Tablet.

## 🧪 11. Testing Summary

The application was tested using eight test cases to verify its main functions, input validation and expected outputs. Interface compatibility was also checked using Phone and Tablet emulator configurations.

### Testing Results

| Test Case | Function | Expected Result | Status |
|---|---|---|---|
| TC1 | Deposit Money | Wallet balance increases and transaction is recorded. | Passed |
| TC2 | Withdraw Money | Wallet balance decreases and transaction is recorded. | Passed |
| TC3 | Add Expense | Wallet balance decreases and expense category is recorded. | Passed |
| TC4 | Budget Management | Budget and remaining amount are displayed correctly. | Passed |
| TC5 | Transaction Details | Selected transaction information is displayed correctly. | Passed |
| TC6 | Share Receipt | Transaction receipt can be shared successfully. | Passed |
| TC7 | Invalid Input | Invalid financial input is rejected with appropriate feedback. | Passed |
| TC8 | Savings Contribution | Savings progress and contribution records are updated correctly. | Passed |

**Final Testing Result: 8/8 Test Cases Passed (100%).**

All eight test cases were successfully completed. The results demonstrate that the main application functions performed as expected during testing.

### Screen-Size Compatibility Testing

MONTRA's interface was tested using two Android emulator screen configurations:

- Phone
- Tablet

The application screens and navigation were checked to ensure the main interface and features remained accessible and usable across both configurations.

## 🛠️ 12. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| XML | User interface design |
| Android Studio | Development environment |
| Gradle | Project build system |
| Git | Version control |
| GitHub | Source code hosting |
| SharedPreferences | Local data storage |

## 📂 13. Project Structure

```text
MONTRA/
├── app/
│   └── src/main/
│       ├── java/com/example/montra/
│       │   ├── MainActivity.kt
│       │   ├── DepositActivity.kt
│       │   ├── WithdrawActivity.kt
│       │   ├── ProfileActivity.kt
│       │   ├── VaultsActivity.kt
│       │   ├── AddPersonalSavingsActivity.kt
│       │   ├── OpenSharedVaultActivity.kt
│       │   ├── TransactionHistoryActivity.kt
│       │   └── TransactionDetailActivity.kt
│       ├── res/
│       │   ├── layout/
│       │   ├── drawable/
│       │   ├── mipmap/
│       │   └── values/
│       └── AndroidManifest.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## ℹ️ 14. About Screen

The MONTRA About Screen provides basic application information, including:

- Application name: MONTRA.
- Application slogan: Your Money, Your Control.
- Application description.
- Main application features.
- Application version: 1.0.
- Application category: Finance.
- GitHub repository link.

## ⚙️ 15. Getting Started

### Prerequisites

- Android Studio.
- Git.
- Android Emulator or Android Device.

### Installation

1. Clone this repository:

```bash
git clone https://github.com/2025478124-dot/Montra.git
```

2. Open Android Studio.
3. Select **Open** and choose the downloaded MONTRA project folder.
4. Wait for Gradle Sync to complete.
5. Run the application using an Android emulator or connected Android device.

## 🚀 16. Future Improvements

- Cloud-based data synchronization.
- Secure user authentication.
- Integration with real banking services.
- Enhanced financial reports and analytics.
- More advanced savings rewards.
- Improved application security.

## ⚠️ 17. Known Limitations

Although MONTRA provides several personal finance and savings management features, the current version has some limitations:

1. **Local Data Storage** — Application data is stored locally using SharedPreferences. Data is not synchronized through cloud storage.
2. **No Real Banking Integration** — MONTRA does not connect to actual bank accounts or process real financial transactions.
3. **No Online Account Synchronization** — Users cannot access synchronized financial data across multiple devices.
4. **Shared Savings Simulation** — Shared savings contributions are demonstrated within the application and do not involve actual money transfers between users.
5. **Limited Financial Reports** — The current version focuses on basic wallet, expense, budget and savings tracking rather than advanced financial analytics.

These limitations may be addressed in future versions to improve the application's functionality and user experience.

## ⚠️ 18. Disclaimer

MONTRA is an educational Android application project. Its wallet and savings features are intended for application demonstration and do not represent actual bank accounts or real-money banking transactions.

## 👨‍💻 19. Author

**Name:** MUHAMMAD AINUL HAKIM BIN ISMAIL

**Student ID:** 2025478124

**Class:** CS2703B2

**Course:** ICT602 – Mobile Technology and Development

**Project:** MONTRA — Your Money, Your Control.

**Role:** Android Application Developer

**Platform:** Android Studio

**Programming Language:** Kotlin

Developed as an individual assignment for educational purposes.

## 📄 20. License

This project is developed for educational purposes.

---

<p align="center">
  **MONTRA — Your Money, Your Control.** 💚
</p>
