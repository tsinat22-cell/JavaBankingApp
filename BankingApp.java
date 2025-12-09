import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class BankingApp {

    private static final Set<Transaction> accountTransactions = new HashSet<>();
    private static double accountBalance = 0.0;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Banking Application Started ---");

        // Add 5 credit transactions
        performTransactions(5, "CREDIT");

        // Add 3 debit transactions
        performTransactions(3, "DEBIT");

        // Demonstrate duplicate transactions
        System.out.println("\n--- Duplicate Transaction Demo ---");
        System.out.print("Enter an amount to create a duplicate transaction: $");
        double duplicateAmount = getValidAmount();

        System.out.println("\nAdding a new transaction of $" + duplicateAmount + " CREDIT...");
        addTransaction(new Transaction("CREDIT", duplicateAmount));

        System.out.println("Trying to add the same transaction again...");
        addTransaction(new Transaction("CREDIT", duplicateAmount));

        // Display final account summary
        System.out.println("\n=== Account Summary ===");
        System.out.println("Total unique transactions: " + accountTransactions.size());
        calculateAndDisplayBalance();
        System.out.printf("Final Account Balance: $%.2f\n", accountBalance);

        scanner.close();
    }

    private static void performTransactions(int count, String type) {
        System.out.println("\nEnter " + count + " " + type + " transactions:");
        for (int i = 1; i <= count; i++) {
            System.out.print(type + " transaction #" + i + " amount: $");
            double amount = getValidAmount();
            addTransaction(new Transaction(type, amount));
        }
    }

    private static void addTransaction(Transaction t) {
        if (accountTransactions.add(t)) {
            System.out.println("  Added: " + t);
        } else {
            System.out.println("  Rejected duplicate: " + t.getType() + " of $" + t.getAmount());
        }
    }

    private static double getValidAmount() {
        double amount = 0;
        while (true) {
            if (scanner.hasNextDouble()) {
                amount = scanner.nextDouble();
                if (amount > 0) break;
                else System.out.print("Amount must be positive. Try again: $");
            } else {
                System.out.print("Invalid input. Enter a number: $");
                scanner.next();
            }
        }
        return amount;
    }

    private static void calculateAndDisplayBalance() {
        accountBalance = 0;
        Iterator<Transaction> iterator = accountTransactions.iterator();
        System.out.println("\nTransaction History:");
        while (iterator.hasNext()) {
            Transaction t = iterator.next();
            System.out.println("  " + t);
            if (t.getType().equals("CREDIT")) accountBalance += t.getAmount();
            else if (t.getType().equals("DEBIT")) accountBalance -= t.getAmount();
        }
    }
}
