package learning.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BankService {
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();
    private int nextTransactionId = 1;

    public Account openAccount(String id, String owner) {
        // TODO milestone 1: validate, reject duplicates, initialize at 0.00.
        throw new BankingException("TODO: open account");
    }

    public Account account(String id) {
        // TODO milestone 1: resolve existing account, reject missing.
        throw new BankingException("TODO: account lookup");
    }

    public List<Account> accounts() { throw new BankingException("TODO: list accounts"); }

    public Transaction deposit(String accountId, BigDecimal amount) {
        // TODO milestone 2: validate, create new balance, record deposit.
        throw new BankingException("TODO: deposit");
    }

    public Transaction withdraw(String accountId, BigDecimal amount) {
        // TODO milestone 2: validate and check funds before debiting.
        throw new BankingException("TODO: withdraw");
    }

    public Transaction transfer(String fromId, String toId, BigDecimal amount) {
        // TODO milestone 3: validate BOTH accounts, amount, funds and different IDs before mutation.
        throw new BankingException("TODO: transfer");
    }

    public List<Transaction> history(String accountId) {
        // TODO milestone 4: filter by source/destination.
        throw new BankingException("TODO: history");
    }

    public List<Transaction> allTransactions() { throw new BankingException("TODO: all transactions"); }

    private Transaction record(TransactionType type, String from, String to, BigDecimal amount) {
        // TODO milestone 2: create a unique transaction and append it to the ledger.
        throw new BankingException("TODO: record transaction");
    }

    private static String required(String value, String label) {
        if (value == null || value.isBlank()) throw new BankingException(label + " is required.");
        return value.strip();
    }

    private static BigDecimal money(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new BankingException("Amount must be positive.");
        }
        try {
            return amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new BankingException("Use at most two decimal places.");
        }
    }

    private static void requireFunds(Account account, BigDecimal amount) {
        if (account.balance().compareTo(amount) < 0) throw new BankingException("Insufficient funds.");
    }
}
