import java.util.Scanner;

abstract class Account {
    private String name;
    private int pin;
    private double balance;
    public Account(String name, int pin, double balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }
    public String getName() { 
        return name; 
    }
    public boolean checkPin(int input) { 
        return input == pin; 
    }
    public double getBalance() { 
        return balance; 
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    public boolean withdraw(double amount) {
        if (canWithdraw(amount)) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }
    public abstract boolean canWithdraw(double amount);
}
class SavingsAccount extends Account {
    private final double MIN_BALANCE = 500;

    public SavingsAccount(String name, int pin, double balance) {
        super(name, pin, balance);
    }
    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= MIN_BALANCE;
    }
}
class CurrentAccount extends Account {
    public CurrentAccount(String name, int pin, double balance) {
        super(name, pin, balance);
    }
    @Override
    public boolean canWithdraw(double amount) {
        return getBalance() - amount >= 0;
    }
}
public class SimpleATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Welcome to Simple ATM ");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Set 4-digit PIN: ");
        int pin = sc.nextInt();
        System.out.print("Enter opening balance: ");
        double balance = sc.nextDouble();

        System.out.print("Account type (1-Savings, 2-Current): ");
        int type = sc.nextInt();

        Account acc;
        if (type == 1) acc = new SavingsAccount(name, pin, balance);
        else acc = new CurrentAccount(name, pin, balance);

        System.out.println("\nAccount created successfully!");
        while (true) {
            System.out.println("\n1-Deposit  2-Withdraw  3-Check Balance  0-Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 : {
                    System.out.print("Amount to deposit: ");
                    double amt = sc.nextDouble();
                    acc.deposit(amt);
                }
                case 2 : {
                    System.out.print("Amount to withdraw: ");
                    double amt = sc.nextDouble();
                    acc.withdraw(amt);
                }
                case 3 : System.out.println("Current Balance: " + acc.getBalance());
                case 0 : {
                    System.out.println("Thank you for using Simple ATM!");
                    System.exit(0);
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }
}