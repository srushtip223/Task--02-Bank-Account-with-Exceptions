
public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Srushti", 5000);

        account.checkBalance();

        account.deposit(2000);
        account.checkBalance();

        try {
            account.withdraw(1500);
            account.checkBalance();

            account.withdraw(10000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        account.checkBalance();
        account.printTransactions();
    }
}
