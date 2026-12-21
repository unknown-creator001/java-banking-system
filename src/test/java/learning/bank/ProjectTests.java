package learning.bank;

import java.math.BigDecimal;

public final class ProjectTests {
    private static int checks;
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        checks++;
    }
    private static void rejects(Runnable action, String message) {
        try { action.run(); }
        catch (BankingException expected) { checks++; return; }
        throw new AssertionError(message);
    }
    private static BigDecimal money(String amount) { return new BigDecimal(amount); }
    public static void main(String[] args) {
        BankService bank = new BankService();
        Account original = bank.openAccount(" A1 ", "Alex");
        bank.openAccount("A2", "Sam");
        check(original.id().equals("A1") && original.balance().equals(money("0.00")), "Open zero-balance account");
        rejects(() -> bank.openAccount("A1", "Duplicate"), "Duplicate");
        rejects(() -> bank.openAccount("A3", " "), "Blank owner");
        check(bank.accounts().size() == 2, "No invalid accounts created");
        Transaction deposit = bank.deposit("A1", money("1000"));
        check(deposit.type() == TransactionType.DEPOSIT && deposit.fromAccount() == null
                && deposit.toAccount().equals("A1"), "Deposit recorded");
        check(original.balance().equals(money("0.00")), "Old snapshot unchanged");
        bank.withdraw("A1", money("100.00"));
        BigDecimal beforeTransfer = bank.account("A1").balance().add(bank.account("A2").balance());
        Transaction transfer = bank.transfer("A1", "A2", money("250.00"));
        check(transfer.type() == TransactionType.TRANSFER && transfer.id() == 3, "Transfer recorded once");
        check(bank.account("A1").balance().equals(money("650.00")), "Source balance");
        check(bank.account("A2").balance().equals(money("250.00")), "Destination balance");
        check(bank.account("A1").balance().add(bank.account("A2").balance()).equals(beforeTransfer), "Conservation");
        check(bank.history("A1").size() == 3 && bank.history("A2").size() == 1, "Both histories");
        rejects(() -> bank.withdraw("A1", money("651")), "Overdraft");
        rejects(() -> bank.transfer("A1", "A2", money("651")), "Transfer overdraft");
        rejects(() -> bank.transfer("A1", "unknown", money("1")), "Unknown destination");
        rejects(() -> bank.transfer("unknown", "A2", money("1")), "Unknown source");
        rejects(() -> bank.transfer("A1", " A1 ", money("1")), "Self transfer");
        rejects(() -> bank.deposit("A1", money("0")), "Zero amount");
        rejects(() -> bank.deposit("A1", money("-1")), "Negative amount");
        rejects(() -> bank.deposit("A1", money("1.001")), "Fractional precision");
        check(bank.account("A1").balance().equals(money("650.00"))
                && bank.account("A2").balance().equals(money("250.00")), "Failed operations unchanged");
        check(bank.allTransactions().size() == 3, "No history for failed operations");
        check(bank.withdraw("A2", money("250")).id() == 4, "IDs not consumed by failure");
        check(bank.account("A2").balance().equals(money("0.00")), "Exact-balance withdrawal");
        try { bank.history("A1").clear(); throw new AssertionError("History must be immutable"); }
        catch (UnsupportedOperationException expected) { checks++; }
        System.out.println("PASS: " + checks + " banking checks");
    }
}
