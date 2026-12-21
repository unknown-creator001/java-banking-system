package learning.bank;

import java.math.BigDecimal;

/** A fictional ledger entry. A null counterpart denotes an external cash operation. */
public record Transaction(int id, TransactionType type, String fromAccount,
                          String toAccount, BigDecimal amount) {}
