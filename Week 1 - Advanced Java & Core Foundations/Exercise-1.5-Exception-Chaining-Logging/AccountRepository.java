import java.sql.SQLException;

public class AccountRepository {

    public double getAccountBalance(String accountId) throws DataAccessException {

        try {
            System.out.println("Fetching balance for account: " + accountId);

            // simulate DB failure
            throw new SQLException("Database connection failed");

        } catch (SQLException e) {

            System.out.println("ERROR: " + e.getMessage());

            // wrap inside custom exception
            throw new DataAccessException("Failed to fetch account balance", e);
        }
    }
}