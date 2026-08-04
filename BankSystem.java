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

public void transferMoney(int fromAccount,int toAccount,double amount){
    BankAccount sender = findAccount(fromAccount);
    BankAccount receiver = findAccount(toAccount);

    if(sender == null || receiver == null) {
        System.out.println("One or Both accounts not found");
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
public void deleteAccount(int accountNumber){
    BankAccount account = findAccount(accountNumber);
    if(account == null) {
        System.out.println("Account not found");
        return;
    }
    accounts.remove(account);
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

}