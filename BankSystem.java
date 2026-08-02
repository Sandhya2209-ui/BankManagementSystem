import java.util.ArrayList;

public class BankSystem {

    final private ArrayList<BankAccount> accounts;

    public BankSystem() {
        accounts = new ArrayList<>();
    }

    // Create a new account
    public void createAccount(int accountNumber, String accountHolder, double balance) {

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
}