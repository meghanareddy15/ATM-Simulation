import java.util.*;

class ATM {
    private double balance = 10000;
    private int pin = 1234;
    private ArrayList<String> transactions = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != pin) {
            System.out.println("Incorrect PIN!");
            return;
        }

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: checkBalance(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: showTransactions(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        balance += amount;
        transactions.add("Deposited ₹" + amount);
        System.out.println("Deposit Successful!");
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            transactions.add("Withdrew ₹" + amount);
            System.out.println("Withdrawal Successful!");
        }
    }

    private void showTransactions() {
        System.out.println("\nTransaction History:");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}
