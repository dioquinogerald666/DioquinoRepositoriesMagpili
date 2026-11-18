package BankAccountExceptionGateKeepers;

import java.util.Scanner;
/**
 * Main
 */
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BankAccount account = new BankAccount(
                "ACC-1001",
                "Alex Cruz",
                500.00);

        System.out.println("=== BANK ACCOUNT EXCEPTION GATEKEEPER ===");

        System.out.println("Account Created: " +
                account.getAccountNumber() +
                " (Holder: " + account.getAccountHolder() + ")");

        System.out.printf("Balance: $%.2f%n", account.getBalance());

        try {

            // Withdrawal
            System.out.print("\nEnter withdrawal amount: ");
            double withdrawal = scanner.nextDouble();

            account.withdraw(withdrawal);

            // Deposit
            System.out.print("\nEnter deposit amount: ");
            double deposit = scanner.nextDouble();

            account.deposit(deposit);

        } catch (InputMismatchException e) {

            System.out.println("\n[EXCEPTION CAUGHT]: Invalid Input!");
            System.out.println("Please enter a valid number.");

        } catch (InsufficientFundsException e) {

            System.out.println("\n[EXCEPTION CAUGHT]: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("\n[EXCEPTION CAUGHT]: Invalid Amount!");
            System.out.println(e.getMessage());

        } finally {

            System.out.println("\n[SESSION COMPLETE]: Transaction log updated.");

            System.out.printf(
                    "Current Balance: $%.2f%n",
                    account.getBalance());

            scanner.close();
        }
    }
}