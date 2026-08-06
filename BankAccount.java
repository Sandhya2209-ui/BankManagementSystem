import java.util.ArrayList;

public class BankAccount {

    // Account details
    private final int accountNumber;
    private final String accountHolder;
    private double balance;
    private final int pin;

    // Stores all transactions performed on this account
    private final ArrayList<String> transactions;

    // Constructor to initialize a new bank account
    public BankAccount(int accountNumber,
                       String accountHolder,
                       double balance,
                       int pin) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;

        transactions = new ArrayList<>();
        transactions.add("Account created with balance ₹" + balance);
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

    // Validates the entered PIN
    public boolean validatePin(int enteredPin) {
        return pin == enteredPin;
    }

    // Deposit with transaction recording enabled
    public void deposit(double amount) {
        deposit(amount, true);
    }

    // Deposit money into the account
    public void deposit(double amount, boolean recordTransaction) {

        balance += amount;

        if (recordTransaction) {
            transactions.add("Deposited ₹" + amount);
        }

        System.out.println("Amount Deposited Successfully!");
    }

    // Withdraw with transaction recording enabled
    public void withdraw(double amount) {
        withdraw(amount, true);
    }

    // Withdraw money from the account
    public void withdraw(double amount, boolean recordTransaction) {

        if (balance >= amount) {

            balance -= amount;

            if (recordTransaction) {
                transactions.add("Withdrawn ₹" + amount);
            }

            System.out.println("Withdrawal Successful!");

        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Display account information
    public void displayDetails() {

        System.out.println("\n----- Account Details -----");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance        : ₹" + balance);
    }

    // Display all transactions of the account
    public void displayTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }

    // Add a custom transaction (used during money transfer)
    public void addTransaction(String message) {
        transactions.add(message);
    }
}