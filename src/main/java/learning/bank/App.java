package learning.bank;

import java.math.BigDecimal;
import java.util.Scanner;

public final class App {
    public static void main(String[] args) {
        BankService bank = new BankService();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Banking Simulator — fictional data only");
            while (true) {
                System.out.println("\n1 Open account  2 Deposit  3 Withdraw  4 Transfer"
                        + "\n5 Balance  6 History  7 Accounts  0 Exit");
                if (!input.hasNextLine()) return;
                String choice = input.nextLine().strip();
                if (choice.equals("0")) return;
                try {
                    switch (choice) {
                        case "1" -> System.out.println(bank.openAccount(
                                ask(input, "Account ID"), ask(input, "Fictional owner")));
                        case "2" -> System.out.println(bank.deposit(ask(input, "Account ID"), amount(input)));
                        case "3" -> System.out.println(bank.withdraw(ask(input, "Account ID"), amount(input)));
                        case "4" -> System.out.println(bank.transfer(ask(input, "From account ID"),
                                ask(input, "To account ID"), amount(input)));
                        case "5" -> System.out.println("Balance: " + bank.account(
                                ask(input, "Account ID")).balance().toPlainString());
                        case "6" -> {
                            var history = bank.history(ask(input, "Account ID"));
                            if (history.isEmpty()) System.out.println("No transactions.");
                            for (Transaction tx : history) System.out.println(tx);
                        }
                        case "7" -> {
                            if (bank.accounts().isEmpty()) System.out.println("No accounts.");
                            for (Account account : bank.accounts()) System.out.println(account);
                        }
                        default -> System.out.println("Choose a menu option.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid decimal amount.");
                } catch (BankingException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (java.util.NoSuchElementException e) {
                    return;
                }
            }
        }
    }

    private static String ask(Scanner input, String label) {
        System.out.print(label + ": ");
        return input.nextLine().strip();
    }

    private static BigDecimal amount(Scanner input) {
        return new BigDecimal(ask(input, "Amount"));
    }
}
