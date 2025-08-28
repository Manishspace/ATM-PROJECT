public class ATMInterface {
    public static void main(String[] args) {
        // You can initialize the account with a starting balance
        BankAccount myAccount = new BankAccount(1000.0); // ₹1000 balance
        ATM atmMachine = new ATM(myAccount);
        atmMachine.start();
    }
}
