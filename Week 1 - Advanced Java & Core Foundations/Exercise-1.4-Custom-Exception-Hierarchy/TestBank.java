public class TestBank {

    public static void main(String[] args) {

        Account a1 = new Account("Alice", 5000);
        Account a2 = new Account("Bob", 2000);

        try {
            BankService.transfer(a1, a2, 3000);
            System.out.println("Transfer successful");

            BankService.transfer(a1, a2, 20000); // fraud case

        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());

        } catch (FraudDetectedException e) {
            System.out.println("Caught: " + e.getMessage());

        } catch (TransactionException e) {
            System.out.println("General transaction error: " + e.getMessage());
        }

        System.out.println(a1);
        System.out.println(a2);
    }
}