import java.util.ArrayList;
public class BankAccount {

    final private int accountNumber;
    final private String accountHolder;
    private double balance;
    final private ArrayList<String> transactions;
    final private int pin;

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

    public boolean validatePin(int enteredPin) {
    return pin == enteredPin;
}

    public void deposit(double amount) {
    deposit(amount, true);
}

    public void deposit(double amount, boolean recordTransaction) {
    balance += amount;

    if (recordTransaction) {
        transactions.add("Deposited ₹" + amount);
    }
        System.out.println("Amount Deposited Successfully!");
    }

    public void withdraw(double amount) {
    withdraw(amount, true);
}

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

    public void displayDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance         : ₹" + balance);
    }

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
public void addTransaction(String message) {
    transactions.add(message);
}
}