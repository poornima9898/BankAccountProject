public class BankAccou {

    private int accountNumber;
    private double balance;

    // Constructor
    public BankAccou(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // View Balance
    public double getBalance(int enteredAccountNumber)
            throws AccMisExce {

        if (this.accountNumber != enteredAccountNumber) {
            throw new AccMisExce(
                "Account number does not match our records."
            );
        }
        return balance;
    }

    // Withdraw Amount
    public void withdraw(int enteredAccountNumber, double amount)
            throws AccMisExce, BankExce {

        if (this.accountNumber != enteredAccountNumber) {
            throw new AccMisExce(
                "Invalid account number. Please try again."
            );
        }

        if (amount <= 0) {
            throw new BankExce(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new BankExce(
                "Insufficient balance. Transaction failed."
            );
        }

        balance -= amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: ₹" + balance);
    }
}

