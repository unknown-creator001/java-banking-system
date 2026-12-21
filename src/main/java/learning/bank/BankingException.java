package learning.bank;

/** A rejected business operation, distinct from parsing errors or programming bugs. */
public final class BankingException extends RuntimeException {
    public BankingException(String message) { super(message); }
}
