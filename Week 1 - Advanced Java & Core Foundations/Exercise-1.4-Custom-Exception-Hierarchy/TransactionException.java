public class TransactionException extends Exception {

    protected String errorCode;

    public TransactionException(String message, String errorCode) {
        super(message + " | ErrorCode: " + errorCode);
        this.errorCode = errorCode;
    }
}