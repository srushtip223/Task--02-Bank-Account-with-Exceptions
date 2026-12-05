
import java.util.ArrayList;

public class BankAccount {

    private String accountHolder;
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        transactions.add("Initial Balance: Rs. " + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;
        transactions.add("Deposited: Rs. " + amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            transactions.add("Failed Withdrawal: Rs. " + amount);
            throw new InsufficientFundsException("Insufficient funds!");
        }

        balance -= amount;
        transactions.add("Withdrawn: Rs. " + amount);
    }

    public void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    public void printTransactions() {
        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
