import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Existing account
        BankAccou account = new BankAccou(12345, 10000.0);

        try {
            System.out.print("Enter your account number: ");
            int accNo = sc.nextInt();

            System.out.println("\n1. View Balance");
            System.out.println("2. Withdraw Money");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    double balance = account.getBalance(accNo);
                    System.out.println("Your current balance is ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double amount = sc.nextDouble();
                    account.withdraw(accNo, amount);
                    break;

                default:
                    System.out.println("Invalid option selected.");
            }

        } catch (AccMisExce e) {
            System.out.println("Error: " + e.getMessage());

        } catch (BankExce e) {
            System.out.println("Bank Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected error occurred.");

        } finally {
            sc.close();
        }
    }
}

