public class TestDataAccess {

    public static void main(String[] args) {

        AccountRepository repo = new AccountRepository();

        try {
            repo.getAccountBalance("ACC123");

        } catch (DataAccessException e) {

            System.out.println("Caught: " + e.getMessage());

            // IMPORTANT TEST
            if (e.getCause() instanceof java.sql.SQLException) {
                System.out.println("Test passed: original SQLException preserved");
            } else {
                System.out.println("Test failed");
            }
        }
    }
}
