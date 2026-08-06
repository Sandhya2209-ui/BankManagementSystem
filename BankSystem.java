import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BankSystem {

    // Stores all bank accounts
    private final ArrayList<BankAccount> accounts;
    // File used to store account information
    private static final String FILE_NAME = "accounts.txt";

    // Constructor - initializes the account list and loads saved accounts
    public BankSystem() {
        accounts = new ArrayList<>();
        loadAccountsFromFile();
    }

    // Create a new bank account
    public void createAccount(int accountNumber, String accountHolder, double balance,int pin) {

    if (findAccount(accountNumber) != null) {
        System.out.println("Account already exists!");
        return;
    }

    BankAccount account =
    new BankAccount(accountNumber, accountHolder, balance, pin);
    accounts.add(account);
    saveAccountsToFile();
    System.out.println("Account created successfully!");
    }

    // Search for an account using the account number
    public BankAccount findAccount(int accountNumber) { 

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }

        }

        return null;
    }


    // Deposit money into an account
    public void depositMoney(int accountNumber, double amount) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {
        account.deposit(amount);
    } else {
        System.out.println("Account not found!");
    }
}

    // Withdraws money after validating the PIN
    public void withdrawMoney(int accountNumber,int pin, double amount) {

    BankAccount account = findAccount(accountNumber);

    if (account == null) {
    System.out.println("Account not found!");
    return;
    }

    if (!account.validatePin(pin)) {
    System.out.println("Invalid PIN!");
    return;
    }
    account.withdraw(amount);
    saveAccountsToFile();
}
    

    // Transfers money from one account to another
    public void transferMoney(int fromAccount,int pin,int toAccount,double amount){
    BankAccount sender = findAccount(fromAccount);
    BankAccount receiver = findAccount(toAccount);

    if(sender == null || receiver == null) {
        System.out.println("One or Both accounts not found");
        return;
    }
    if (!sender.validatePin(pin)) {
    System.out.println("Invalid PIN!");
    return;
    }

    if(amount <= 0) {
        System.out.println("Invalid transfer amount");
        return;
    }

    if(sender.getBalance() < amount){
        System.out.println("Insufficient Balance!");
        return;
    }
    sender.withdraw(amount, false);
    receiver.deposit(amount, false);

    sender.addTransaction("Transferred ₹" + amount +
        " to Account " + toAccount);

    receiver.addTransaction("Received ₹" + amount +
        " from Account " + fromAccount);

   saveAccountsToFile();
   System.out.println("Money transferred successfully!");
}

    // Displays details of all bank accounts
    public void displayAllAccounts() {
    if(accounts.isEmpty()){
        System.out.println("No accounts found!");
        return;
    }
    System.out.println("\n===== ALL ACCOUNTS =====");
    for(BankAccount account : accounts){
        account.displayDetails();
        System.out.println("----------------------");
    }
}


    // Displays details of a specific account
    public void displayAccount(int accountNumber) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {
        account.displayDetails();
    } else {
        System.out.println("Account not found!");
    }
}

    // Deletes an account after PIN verification
    public void deleteAccount(int accountNumber,int pin){
    BankAccount account = findAccount(accountNumber);
    if(account == null) {
        System.out.println("Account not found");
        return;
    }
    if (!account.validatePin(pin)) {
    System.out.println("Invalid PIN!");
    return;
}
    accounts.remove(account);
    saveAccountsToFile();
    System.out.println("Account deleted successfully!");
}

    // Displays transaction history of an account
    public void viewTransactionHistory(int accountNumber) {

    BankAccount account = findAccount(accountNumber);

    if (account == null) {
        System.out.println("Account not found!");
        return;
    }

    account.displayTransactionHistory();
}

    // Saves all account details to the file
    public void saveAccountsToFile() {

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

        for (BankAccount account : accounts) {

            writer.write(
                    account.getAccountNumber() + "," +
                    account.getAccountHolder() + "," +
                    account.getBalance() + "," +
                    account.getPin()
            );

            writer.newLine();
        }

        System.out.println("Accounts saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving accounts: " + e.getMessage());
    }
}

    // Loads account details from the file when the program starts
    private void loadAccountsFromFile() {

    try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            int accountNumber = Integer.parseInt(data[0]);
            String accountHolder = data[1];
            double balance = Double.parseDouble(data[2]);
            int pin = Integer.parseInt(data[3]);

            BankAccount account = new BankAccount(accountNumber, accountHolder, balance,pin);
            accounts.add(account);
        }

        System.out.println("Accounts loaded successfully!");

    } catch (IOException e) {
        System.out.println("No existing accounts found.");
    }
}
}