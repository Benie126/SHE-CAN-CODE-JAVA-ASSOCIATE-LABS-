public class InsufficientFundsException extends TransactionException {

    public InsufficientFundsException(String errorCode) {
        super("Insufficient funds", errorCode);
    }
}
