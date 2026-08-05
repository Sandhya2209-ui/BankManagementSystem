import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BankSystem {

    final private ArrayList<BankAccount> accounts;
    private static final String FILE_NAME = "accounts.txt";

    public BankSystem() {
        accounts = new ArrayList<>();
        loadAccountsFromFile();
    }

    // Create a new account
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

    // Search account by account number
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


// Display account details
public void displayAccount(int accountNumber) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {
        account.displayDetails();
    } else {
        System.out.println("Account not found!");
    }
}
//Delete Account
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
public void viewTransactionHistory(int accountNumber) {

    BankAccount account = findAccount(accountNumber);

    if (account == null) {
        System.out.println("Account not found!");
        return;
    }

    account.displayTransactionHistory();
}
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