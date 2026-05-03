package Q28;

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        // Precondition
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = balance;
    }

    public void deposit(double amount) {
        // Precondition
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }

        balance += amount;

        // Postcondition
        assert balance >= 0 : "Balance should never be negative";
    }

    public void withdraw(double amount) {
        // Precondition
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        balance -= amount;

        // Postcondition
        assert balance >= 0 : "Balance should not be negative";
    }

    public double getBalance() {
        return balance;
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);

        acc.deposit(500);
        acc.withdraw(300);

        System.out.println("Balance: " + acc.getBalance());
    }
}
