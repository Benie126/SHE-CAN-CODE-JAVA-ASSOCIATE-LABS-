public class FraudDetectedException extends TransactionException {

    public FraudDetectedException(String errorCode) {
        super("Fraud detected", errorCode);
    }
}
