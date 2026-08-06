import java.util.Scanner;

public class Main {

    // Main method - Program starts here
    public static void main(String[] args) {

        // Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        // Create BankSystem object
        BankSystem bank = new BankSystem();

        int choice;

        // Display menu repeatedly until the user chooses Exit
        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Display Account Details");
            System.out.println("6. View All Accounts");
            System.out.println("7. Delete Account");
            System.out.println("8. View Transaction History");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            // Perform operation based on user's choice
            switch (choice) {

                // Create a new bank account
                case 1:

                    System.out.print("Enter Account Number: ");
                    int accountNumber = sc.nextInt();
                    sc.nextLine(); // Consume newline

                    System.out.print("Enter Account Holder Name: ");
                    String accountHolder = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Create 4-digit PIN: ");
                    int pin = sc.nextInt();

                    bank.createAccount(accountNumber, accountHolder, balance, pin);
                    break;

                // Deposit money into an account
                case 2:

                    System.out.print("Enter Account Number: ");
                    int depositAcc = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double amount = sc.nextDouble();

                    bank.depositMoney(depositAcc, amount);
                    break;

                // Withdraw money after PIN verification
                case 3:

                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    pin = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextDouble();

                    bank.withdrawMoney(accountNumber, pin, amount);
                    break;

                // Transfer money between two accounts
                case 4:

                    System.out.print("Enter Sender Account Number: ");
                    int fromAcc = sc.nextInt();

                    System.out.print("Enter Receiver Account Number: ");
                    int toAcc = sc.nextInt();

                    System.out.print("Enter Sender PIN: ");
                    pin = sc.nextInt();

                    System.out.print("Enter Amount to Transfer: ");
                    double transferAmount = sc.nextDouble();

                    bank.transferMoney(fromAcc, pin, toAcc, transferAmount);
                    break;

                // Display details of a particular account
                case 5:

                    System.out.print("Enter Account Number: ");
                    int displayAcc = sc.nextInt();

                    bank.displayAccount(displayAcc);
                    break;

                // Display all accounts
                case 6:

                    bank.displayAllAccounts();
                    break;

                // Delete an account after PIN verification
                case 7:

                    System.out.print("Enter Account Number to Delete: ");
                    int deleteAcc = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    pin = sc.nextInt();

                    bank.deleteAccount(deleteAcc, pin);
                    break;

                // View transaction history of an account
                case 8:

                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    bank.viewTransactionHistory(accountNumber);
                    break;

                // Exit the application
                case 9:

                    System.out.println("Thank you for using Bank Management System!");
                    sc.close();
                    return;

                // Handle invalid menu choice
                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);
    }
}