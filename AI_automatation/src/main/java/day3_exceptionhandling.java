
class BankkAccount {

    private int accountNo;
    private String holderName;
    private double balance;

    // Constructor
    public BankkAccount(int accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }
        balance += amount;
        System.out.println("Amount deposited: " + amount);
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance -= amount;
        System.out.println("Amount withdrawn: " + amount);
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Display details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

// Main class
public class day3_exceptionhandling {

    public static void main(String[] args) {

        BankkAccount account;
        account = new BankkAccount(101, "Bitti", 5000);

        try {
            account.displayDetails();

            account.deposit(2000);
            account.withdraw(1000);
            account.withdraw(10000);

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("\nTransaction completed.");
            System.out.println("Final Balance: " +
                    account.getBalance());
        }
    }
}
