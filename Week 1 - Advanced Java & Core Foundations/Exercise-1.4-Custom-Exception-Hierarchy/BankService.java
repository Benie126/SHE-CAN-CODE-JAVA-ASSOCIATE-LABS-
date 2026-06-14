public class BankService {

    public static void transfer(Account from, Account to, double amount)
            throws TransactionException {

        if (amount > 10000) {
            throw new FraudDetectedException("FRD001");
        }

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("FND001");
        }

        from.debit(amount);
        to.credit(amount);
    }
}
