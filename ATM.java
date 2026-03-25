import java.util.*;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.println("=== Create Your ATM Account ===");
        System.out.print("Create 4-digit PIN: ");
        int createdPin = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double initialBalance = sc.nextDouble();

        Account account = new Account(createdPin, initialBalance);

        
        System.out.println("\n=== ATM Login ===");
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (account.checkPin(enteredPin)) {
                loggedIn = true;
                System.out.println("Login Successful! ✅");
                break;
            } else {
                attempts++;
                System.out.println("Wrong PIN! ❌ Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("Card blocked! 🚫");
            sc.close();
            return;
        }

        
        int choice;
        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Mini Statement (Last 5)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your Balance: " + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;

                case 4:
                    System.out.print("Enter old PIN: ");
                    int oldPin = sc.nextInt();
                    System.out.print("Enter new PIN: ");
                    int newPin = sc.nextInt();
                    account.changePin(oldPin, newPin);
                    break;

                case 5:
                    account.printMiniStatement();
                    break;

                case 6:
                    System.out.println("Thank you for using ATM. Bye! 👋");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}

class Account {
    private int pin;
    private double balance;
    private Queue<String> last5 = new LinkedList<>();

    public Account(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
        addTxn("Account created with balance " + balance);
    }

    public boolean checkPin(int enteredPin) {
        return enteredPin == pin;
    }

    public double getBalance() {
        addTxn("Checked balance " + balance);
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTxn("Deposited " + amount + " | Balance " + balance);
            System.out.println(amount + " deposited successfully.");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            addTxn("Withdrawn " + amount + " | Balance " + balance);
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void changePin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            addTxn("PIN changed successfully");
            System.out.println("PIN changed successfully! 🔐");
        } else {
            System.out.println("Old PIN incorrect!");
        }
    }

    public void printMiniStatement() {
        System.out.println("\n--- Last 5 Transactions ---");
        if (last5.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (String t : last5) {
            System.out.println("- " + t);
        }
    }

    private void addTxn(String msg) {
        if (last5.size() == 5) last5.poll(); 
        last5.offer(msg);
    }
}