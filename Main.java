import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankSystem bank = new BankSystem();

        int choice;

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
            

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    int accountNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String accountHolder = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Create 4-digit PIN: ");
                    int pin = sc.nextInt();

                    bank.createAccount(accountNumber,accountHolder, balance,pin);

                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    int depositAcc = sc.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    double amount = sc.nextDouble();

                    bank.depositMoney(depositAcc, amount);

                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    pin = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextDouble();

                    bank.withdrawMoney(accountNumber, pin, amount);
                    break;   

                case 4:
                    System.out.println("Enter sender account number: ");
                    int fromAcc = sc.nextInt();

                    System.out.println("Enter receiver account number: ");
                    int toAcc = sc.nextInt();

                    System.out.println("Enter sender's pin: ");
                    pin = sc.nextInt();

                    System.out.println("Enter amount to transfer: ");
                    double transferAmount = sc.nextDouble();

                    bank.transferMoney(fromAcc , pin,toAcc, transferAmount);
                    break;


                case 5:

                    System.out.print("Enter Account Number: ");
                    int displayAcc = sc.nextInt();

                    bank.displayAccount(displayAcc);

                    break;

                case 6:

                    bank.displayAllAccounts();
                    break;

                case 7:

                    System.out.print("Enter Account Number to Delete: ");
                    int deleteAcc = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    pin = sc.nextInt();

                    bank.deleteAccount(deleteAcc,pin);
                    break;

                
                case 8:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    bank.viewTransactionHistory(accountNumber);
                    break;

                case 9:
                    System.out.println("Thank you for using Bank Management System!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}