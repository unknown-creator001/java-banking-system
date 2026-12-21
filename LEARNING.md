# Project 3 — Banking System Simulator

## Goal

Practice encapsulation, service-layer business rules, custom exceptions, validation before mutation and tests for invariants. Complete Projects 1 and 2 first. This uses fictional balances only; do not enter any real banking information.

Example: open A1 (Alex) and A2 (Sam). Deposit 1000.00 to A1, withdraw 100.00, then transfer 250.00 to A2. A1 must be 650.00 and A2 250.00. The transfer does not change their combined 900.00.

## Quick Java concepts before coding

Exact decimal arithmetic is important in this simulation:

    import java.math.BigDecimal;
    var a = new BigDecimal("0.10");
    var b = new BigDecimal("0.20");
    System.out.println(a.add(b)); // 0.30
    System.out.println(a.compareTo(b)); // negative

BigDecimal is immutable. compareTo compares numeric value; equals also considers scale (number of decimal digits). Normalize successful amounts to scale 2 before storing them.

An invariant is a condition that must always hold. Here: every account balance is nonnegative; a successful transfer changes two balances by equal and opposite amounts; failed business operations do not alter account records or history. A custom exception describes a rejected operation, and the CLI catches it to present a useful message.

Think of a service as the entry point for a business operation. The CLI calls it, the service validates input and updates in-memory state, and tests call the same service without a console. This organization also prepares you to introduce REST controllers and a database later.

## 1. Model states and operations (45–60 min)

Read Account, Transaction and TransactionType. Account is an immutable snapshot; updating balance creates a new value. Transaction is a record of a successful operation (DEPOSIT, WITHDRAWAL, TRANSFER). A deposit has no source account and a withdrawal has no destination account.

Implement openAccount, account and accounts. IDs are unique, case-sensitive, and stripped of outer spaces. Initial balance is exactly 0.00. Throw BankingException for rule violations. Return immutable snapshots so a caller cannot edit the map.

## 2. Money and validation (45–60 min)

Read and trace the money helper. BigDecimal supports exact decimal arithmetic. Use setScale(2, RoundingMode.UNNECESSARY) so nonzero digits beyond two decimal places are rejected rather than silently rounded. Compare amounts with signum or compareTo, not raw double arithmetic.

Implement deposit: resolve account, normalize and validate a strictly positive amount, replace the account with its new balance, and append a DEPOSIT transaction. IDs are sequential for successful transactions only.

Implement withdraw similarly but first reject amounts greater than the balance. The balance must never be negative.

## 3. Transfer (60–90 min)

Resolve both account IDs and reject transfers to the same account. Validate amount and sufficient funds before any mutation. Calculate both new balances before saving either; replace both records and append exactly one TRANSFER transaction.

Trace the failure case: if A2 does not exist, A1's balance must not change. Then trace a failed withdrawal. Test conservation of total money during transfer.

Important: this is single-threaded and in memory. Validation-before-mutation protects expected business-rule failures, but does not provide database transactions, durability, or thread safety. Do not use this design for real banking.

## 4. History and CLI (45–60 min)

Implement history: verify the account exists, filter all transactions where its ID matches either the source or destination, and return an immutable list in operation order. Implement allTransactions as an immutable snapshot.

Try the sample scenario in the CLI. Test blank owner/ID, unknown account, invalid numeric input, insufficient balance, self-transfer, amount with too many decimal digits, and a transfer that would overdraw the source. Every rejected business operation must leave state and history unchanged.

## 5. Independent challenges (60–120 min)

- Add per-account statement totals (deposits, withdrawals, transfers in/out).
- Add a configurable daily withdrawal limit using explicit transaction dates.
- Add a persistence adapter for simulated accounts and history; document recovery behavior.
- Design (do not yet implement) a database-backed transfer that uses one database transaction, authorization, an audit record and concurrency safeguards.

Write more tests before changing the service. These extensions are not included in main.

## Checkpoint: done when

- [ ] Run the example with correct balances and transaction history.
- [ ] Explain why BigDecimal is used, what immutable records protect, and where they do not guarantee thread safety.
- [ ] Verify failed transfers do not change balances or create history.
- [ ] Explain why transfer conserves the combined balance.
- [ ] All supplied checks pass on your learning branch and at least one extension is implemented independently.

Limitations: educational simulation, no real money, identity verification, authentication, authorization, external transfers, durable storage, concurrency, or regulatory compliance. Production financial systems require much more than this project.
