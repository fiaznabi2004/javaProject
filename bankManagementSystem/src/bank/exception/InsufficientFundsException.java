package bank.exception;

/**
 * InsufficientFundsException
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}