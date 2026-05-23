

public class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {

        this.account = account;
    }

    public void checkBalance() {

        System.out.println("Current Balance: ₹"
                + account.getBalance());
    }

    public void deposit(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Deposit Amount!");
            return;
        }

        account.deposit(amount);

        System.out.println("₹" + amount
                + " Deposited Successfully!");
    }

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Withdraw Amount!");
            return;
        }

        if (amount > account.getBalance()) {

            System.out.println("Insufficient Balance!");
            return;
        }

        account.withdraw(amount);

        System.out.println("₹" + amount
                + " Withdrawn Successfully!");
    }
}