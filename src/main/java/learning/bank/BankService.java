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
        String key = required(id, "Account ID");
        if (accounts.containsKey(key)) throw new BankingException("Duplicate account ID.");
        Account account = new Account(key, required(owner, "Owner"), BigDecimal.ZERO.setScale(2));
        accounts.put(key, account);
        return account;
    }

    public Account account(String id) {
        Account account = accounts.get(required(id, "Account ID"));
        if (account == null) throw new BankingException("Account not found.");
        return account;
    }

    public List<Account> accounts() { return List.copyOf(accounts.values()); }

    public Transaction deposit(String accountId, BigDecimal amount) {
        Account target = account(accountId);
        BigDecimal value = money(amount);
        accounts.put(target.id(), target.withBalance(target.balance().add(value)));
        return record(TransactionType.DEPOSIT, null, target.id(), value);
    }

    public Transaction withdraw(String accountId, BigDecimal amount) {
        Account source = account(accountId);
        BigDecimal value = money(amount);
        requireFunds(source, value);
        accounts.put(source.id(), source.withBalance(source.balance().subtract(value)));
        return record(TransactionType.WITHDRAWAL, source.id(), null, value);
    }

    public Transaction transfer(String fromId, String toId, BigDecimal amount) {
        Account source = account(fromId);
        Account target = account(toId);
        if (source.id().equals(target.id())) throw new BankingException("Choose two different accounts.");
        BigDecimal value = money(amount);
        requireFunds(source, value);

        // Complete all expected validation and calculate both balances before modifying state.
        Account debited = source.withBalance(source.balance().subtract(value));
        Account credited = target.withBalance(target.balance().add(value));
        accounts.put(debited.id(), debited);
        accounts.put(credited.id(), credited);
        return record(TransactionType.TRANSFER, source.id(), target.id(), value);
    }

    public List<Transaction> history(String accountId) {
        String id = account(accountId).id();
        List<Transaction> result = new ArrayList<>();
        for (Transaction tx : transactions) {
            if (id.equals(tx.fromAccount()) || id.equals(tx.toAccount())) result.add(tx);
        }
        return List.copyOf(result);
    }

    public List<Transaction> allTransactions() { return List.copyOf(transactions); }

    private Transaction record(TransactionType type, String from, String to, BigDecimal amount) {
        Transaction tx = new Transaction(nextTransactionId++, type, from, to, amount);
        transactions.add(tx);
        return tx;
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
