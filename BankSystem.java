import java.util.ArrayList;

public class BankSystem {

    final private ArrayList<BankAccount> accounts;

    public BankSystem() {
        accounts = new ArrayList<>();
    }

    // Create a new account
    public void createAccount(int accountNumber, String accountHolder, double balance) {

    if (findAccount(accountNumber) != null) {
        System.out.println("Account already exists!");
        return;
    }

    BankAccount account = new BankAccount(accountNumber, accountHolder, balance);
    accounts.add(account);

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

public void withdrawMoney(int accountNumber, double amount) {

    BankAccount account = findAccount(accountNumber);

    if (account != null) {
        account.withdraw(amount);
    } else {
        System.out.println("Account not found!");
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

}