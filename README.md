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
| Theme | Finance and Commerce |

---

# 1. Project Overview

MONTRA is a personal finance and savings management Android application developed to help users manage their daily finances, monitor expenses, control monthly budgets, and achieve savings goals.

The application provides a centralised platform for managing wallet transactions, tracking spending activities, and maintaining personal and shared savings.

MONTRA aims to encourage responsible financial habits through a simple, organised, and user-friendly mobile interface.

## 1.1 Problem Statement

Managing personal finances can be challenging, especially for students and individuals who need to control their daily spending.

Common problems include:

- Difficulty tracking daily expenses.
- Lack of awareness of remaining monthly budgets.
- Difficulty monitoring savings progress.
- Difficulty managing shared savings goals.
- Lack of a convenient platform to review financial transactions.

MONTRA addresses these problems by providing financial management and savings features in one Android application.

## 1.2 Target Users

- University and college students.
- Individuals managing personal finances.
- Users who want to monitor monthly expenses.
- Individuals or groups saving towards shared financial goals.

## 1.3 Project Objectives

1. To develop an Android application for personal finance management.
2. To provide wallet deposit and withdrawal functionality.
3. To allow users to monitor monthly budgets and expenses.
4. To provide personal and shared savings features.
5. To maintain transaction records for financial monitoring.
6. To encourage consistent and responsible saving habits.

---

# 2. System Features and Processing Logic

## 2.1 Wallet Management

Users can:
- Deposit money into their wallet.
- Withdraw money from their wallet.
- View their current wallet balance.

**Processing rules:**
- A valid deposit increases the wallet balance.
- A valid withdrawal decreases the wallet balance.
- A withdrawal must not exceed the available wallet balance.
- The wallet balance is updated after a successful transaction.

<!-- Upload: screenshots/Deposit Output.png -->
![Deposit Processing](screenshots/Deposit%20Output.png)

<!-- Upload: screenshots/Withdrawal Output.png -->
![Withdrawal Processing](screenshots/Withdrawal%20Output.png)

## 2.2 Transaction Management

Users can:
- View transaction history.
- View individual transaction details.
- Review previous financial activities.
- Share transaction receipts through Android sharing functionality.

Each recorded transaction contains relevant information such as transaction type, amount, date, and transaction details.

<!-- Upload: screenshots/Transaction History.png -->
![Transaction History](screenshots/Transaction%20History.png)

<!-- Upload: screenshots/Transaction Details.png -->
![Transaction Details](screenshots/Transaction%20Details.png)

## 2.3 Monthly Budget Management

Users can:
- Set a monthly budget.
- Monitor total spending.
- View their remaining budget.

**Processing rule:**

Remaining Budget = Monthly Budget − Recorded Expenses

The remaining budget is updated when expenses are recorded.

<!-- Upload: screenshots/Wallet & Budget.png -->
![Monthly Budget](screenshots/Wallet%20%26%20Budget.png)

## 2.4 Expense Tracking

Users can:
- Record expenses.
- Select expense categories.
- Monitor their spending activities.

Recorded expenses are used to monitor monthly spending and budget usage.

<!-- Upload: screenshots/Expense Output.png -->
![Expense Processing](screenshots/Expense%20Output.png)

## 2.5 Personal Savings Vault

Users can:
- Create personal savings goals.
- Set a savings target.
- Contribute money towards their target.
- Monitor their savings progress.

The savings progress is updated when a contribution is successfully recorded.

<!-- Upload: screenshots/Personal Savings Vault.png -->
![Personal Savings Vault](screenshots/Personal%20Savings%20Vault.png)

## 2.6 Shared Savings Vault

Users can:
- Access a shared savings vault.
- Set a shared savings target.
- Record contributions.
- Monitor shared savings progress.

This feature is designed for users who want to save together towards a common goal.

<!-- Upload: screenshots/Shared Savings Vault.png -->
![Shared Savings Vault](screenshots/Shared%20Savings%20Vault.png)

## 2.7 Rewards

MONTRA includes a rewards feature designed to encourage users to achieve their savings goals and maintain consistent saving habits.

## 2.8 Profile and About

Users can access their profile and view information about the application and its developer.

<!-- Upload: screenshots/Profile.png -->
![Profile and About](screenshots/Profile.png)

---

# 3. Input Validation and Error Handling

MONTRA uses input validation to reduce incorrect financial entries and prevent invalid transactions.

The application accepts financial information through user input fields and provides controls for selecting or performing application actions.

## 3.1 Input Validation Rules

The application applies validation to important financial inputs, including:

1. **Deposit Amount** – The amount must be entered correctly and must be greater than zero.
2. **Withdrawal Amount** – The amount must be valid and cannot exceed the available wallet balance.
3. **Expense Amount** – The amount must be valid and greater than zero.
4. **Savings Contribution** – The contribution must be valid and follow the applicable savings rules.
5. **Monthly Budget** – The budget amount must be valid before it is saved.

## 3.2 Error Handling

The application provides validation feedback for invalid entries, such as:

- Empty input.
- Zero or negative amounts.
- Withdrawal exceeding available balance.
- Invalid savings contribution.

Validation messages guide users to correct their entries before proceeding.

## 3.3 Validation Evidence

<!-- Upload: screenshots/Empty Input Error.png -->
![Empty Input Validation](screenshots/Empty%20Input%20Error.png)

<!-- Upload: screenshots/Invalid Amount Error.png -->
![Invalid Amount Validation](screenshots/Invalid%20Amount%20Error.png)

<!-- Upload: screenshots/Insufficient Balance Error.png -->
![Insufficient Balance Validation](screenshots/Insufficient%20Balance%20Error.png)

---

# 4. Mobile Features and Application Structure

MONTRA is developed as an Android mobile application with three main navigation destinations.

## 4.1 Main Navigation Destinations

**1. Home**
- Displays wallet information.
- Provides access to monthly budget and expense information.
- Shows financial summaries.

**2. Vaults**
- Provides access to personal savings.
- Provides access to shared savings.
- Displays savings progress.

**3. Profile**
- Displays profile information.
- Provides access to application information.

## 4.2 Local Data Storage and Retrieval

MONTRA uses SharedPreferences for local data storage.

The application stores relevant financial information locally and retrieves saved information when the application is accessed again.

This allows users to retain their locally saved information between application sessions.

## 4.3 Android Sharing Functionality

MONTRA uses Android sharing functionality to allow users to share transaction receipts through available sharing applications.

<!-- Upload: screenshots/Share Receipt.png -->
![Android Share Receipt](screenshots/Share%20Receipt.png)

## 4.4 Application Structure

The application is organised into separate activities and resource directories to support different features.

Main Kotlin files:

- `MainActivity.kt`
- `DepositActivity.kt`
- `WithdrawActivity.kt`
- `ProfileActivity.kt`
- `VaultsActivity.kt`
- `AddPersonalSavingsActivity.kt`
- `OpenSharedVaultActivity.kt`
- `TransactionHistoryActivity.kt`
- `TransactionDetailActivity.kt`

Other components:

- `res/layout/` – XML layout files.
- `res/drawable/` – Drawable and image resources.
- `res/mipmap/` – Application launcher icons.
- `AndroidManifest.xml` – Application configuration.

---

# 5. Interface Design, Accessibility and Customization

MONTRA uses a consistent visual identity to provide a clear and user-friendly experience.

## 5.1 Interface Design

The interface includes:

- Dark navy and green colour theme.
- Consistent MONTRA application identity.
- Organised content and navigation.
- Readable financial information.
- Custom application launcher icon.

## 5.2 Phone Layout

<!-- Upload: screenshots/Phone Layout.png -->
![MONTRA Phone Layout](screenshots/Phone%20Layout.png)
![MONTRA Phone Layout](screenshots/Phone%20Layout(2).png)
![MONTRA Phone Layout](screenshots/Phone%20Layout(3).png)
![MONTRA Phone Layout](screenshots/Phone%20Layout(4).png)


## 5.3 Tablet Layout

<!-- Upload: screenshots/Tablet Layout.png -->
![MONTRA Tablet Layout](screenshots/Tablet%20Layout.png)
![MONTRA Tablet Layout](screenshots/Tablet%20Layout(2).png)
![MONTRA Tablet Layout](screenshots/Tablet%20Layout(3).png)
![MONTRA Tablet Layout](screenshots/Tablet%20Layout(4).png)


The application was tested using Phone and Tablet emulator configurations to evaluate its layout on different screen sizes.

## 5.4 Launcher Icon

<!-- Upload: screenshots/montra-logo.png -->
![MONTRA Launcher Icon](screenshots/montra-logo.png)

---

# 6. Testing and Quality Assurance

MONTRA was tested to evaluate its main functions, financial processing, and input handling.

A total of eight test cases were performed.

## 6.1 Test Cases and Results

| Test Case | Description | Expected Result | Status |
|---|---|---|---|
| TC1 | Deposit | Wallet balance increases correctly | Passed |
| TC2 | Withdrawal | Wallet balance decreases correctly | Passed |
| TC3 | Expense | Expense is recorded correctly | Passed |
| TC4 | Monthly Budget | Budget information is updated correctly | Passed |
| TC5 | Transaction Details | Transaction details are displayed | Passed |
| TC6 | Share Receipt | Receipt sharing functionality works | Passed |
| TC7 | Invalid Input | Invalid input is handled appropriately | Passed |
| TC8 | Savings Contribution | Savings contribution is recorded correctly | Passed |

**Overall Testing Result: 8/8 Test Cases Passed (100%).**

## 6.2 Testing Categories

The testing process covers the following areas:

- Normal operation testing – checking successful financial transactions.
- Invalid input testing – checking how the application handles incorrect entries.
- Boundary and balance-related testing – checking financial restrictions such as available wallet balance.
- Feature testing – checking transaction details, sharing, budgeting, and savings.


---

# 7. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Application programming language |
| XML | User interface design |
| Android Studio | Application development environment |
| SharedPreferences | Local data storage |
| Android SDK | Android application development |
| Git | Version control |
| GitHub | Source code repository |

---

# 8. Project Setup and Installation

## 8.1 GitHub Repository

The MONTRA source code is available on GitHub.

**Repository:** [MONTRA GitHub Repository](https://github.com/2025478124-dot/Montra)

## 8.2 Clone the Repository

```bash
git clone https://github.com/2025478124-dot/Montra.git
```

## 8.3 Open and Run the Application

1. Open Android Studio.
2. Select Open Project.
3. Locate the cloned MONTRA project folder.
4. Wait for Gradle synchronisation to complete.
5. Select an Android emulator or compatible Android device.
6. Click Run to launch the application.

---

# 9. About the Application

**Application Name:** MONTRA  
**Tagline:** Your Money, Your Control.  
**Developer:** MUHAMMAD AINUL HAKIM BIN ISMAIL  
**Student ID:** 2025478124  
**Class:** CS2703B2  
**Course:** ICT602 – Mobile Technology and Development

**GitHub Repository:** [https://github.com/2025478124-dot/Montra](https://github.com/2025478124-dot/Montra)

---

# 10. Future Improvements

Possible future improvements include:

- Cloud database integration.
- User authentication and account management.
- Real bank integration.
- Automatic savings contributions.
- More detailed financial reports and charts.
- Improved shared savings collaboration.
- Additional rewards and achievements.

---

# 11. Known Limitations

The current version of MONTRA has the following limitations:

- Financial data is stored locally using SharedPreferences.
- The application does not provide real bank integration.
- Shared savings functionality is simulated.
- Data is not synchronised across multiple devices through a cloud database.
- Financial reports and analytics are limited.

---

# 12. Disclaimer

MONTRA is developed for educational purposes as part of the ICT602 Mobile Technology and Development individual assignment.

The application demonstrates personal finance management concepts and does not function as a real banking application.

---

# 13. Author

**MUHAMMAD AINUL HAKIM BIN ISMAIL**

Student ID: 2025478124  
Class: CS2703B2  
Course: ICT602 – Mobile Technology and Development

---

# 14. License

This project was developed for academic and educational purposes.
