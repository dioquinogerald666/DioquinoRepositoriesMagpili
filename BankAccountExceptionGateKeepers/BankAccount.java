package BankAccountExceptionGateKeepers;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit must be greater than 0.");
        }

        balance += amount;
        System.out.printf("Successfully deposited: $%.2f%n", amount);
    }

    // Withdraw method
    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal must be greater than 0.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    String.format(
                            "Insufficient Funds!%nRequired: $%.2f, Available: $%.2f",
                            amount, balance));
        }

        balance -= amount;
        System.out.printf("Successfully withdrawn: $%.2f%n", amount);
    }
}
