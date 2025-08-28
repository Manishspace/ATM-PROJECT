import java.util.Scanner;

public class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            System.out.println("\n🏦 Welcome to the ATM");
            System.out.println("1️⃣ Check Balance");
            System.out.println("2️⃣ Deposit");
            System.out.println("3️⃣ Withdraw");
            System.out.println("4️⃣ Exit");
            System.out.print("👉 Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("💰 Current Balance: ₹" + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ₹");
                    double depositAmt = scanner.nextDouble();
                    account.deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ₹");
                    double withdrawAmt = scanner.nextDouble();
                    account.withdraw(withdrawAmt);
                    break;
                case 4:
                    System.out.println("👋 Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("❗ Invalid option. Please try again.");
            }

        } while (choice != 4);
    }
}
